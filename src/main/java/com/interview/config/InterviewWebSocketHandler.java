package com.interview.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interview.Service.ResumeService;
import com.interview.pojo.InterviewContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.client.WebSocketClient;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import javax.websocket.ContainerProvider;
import javax.websocket.WebSocketContainer;
import java.io.IOException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class InterviewWebSocketHandler implements WebSocketHandler {

    @Autowired
    private ResumeService resumeService;

    // AI服务的WebSocket地址
    private static final String AI_WS_URL = "ws://43.153.206.177:8000/api/ws/interview";

    // 存储所有上下文，key: userName（用用户名关联三方）
    private final ConcurrentHashMap<String, InterviewContext> contexts = new ConcurrentHashMap<>();

    // 存储移动端会话，key: sessionId -> userName
    private final ConcurrentHashMap<String, String> sessionToUser = new ConcurrentHashMap<>();

    //储存
    private final ConcurrentHashMap<String, JsonNode> cv_turn = new ConcurrentHashMap<>();

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final WebSocketClient webSocketClient;

    public InterviewWebSocketHandler() {
        // 获取 WebSocket 容器并设置缓冲区大小
        WebSocketContainer container = ContainerProvider.getWebSocketContainer();
        container.setDefaultMaxTextMessageBufferSize(10 * 1024 * 1024);   // 10MB
        container.setDefaultMaxBinaryMessageBufferSize(10 * 1024 * 1024); // 10MB
        this.webSocketClient = new StandardWebSocketClient(container);
    }

    // ==================== 连接建立 ====================

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String query = session.getUri().getQuery();
        String clientType = extractParam(query, "clientType");
        String userName = extractParam(query, "userName");

        log.info("新连接 - clientType: {}, userName: {}", clientType, userName);

        if ("mobile".equals(clientType)) {
            handleMobileConnection(session, userName);
        } else if ("ue5".equals(clientType)) {
            handleUE5Connection(session, userName);
        } else {
            log.error("未知的客户端类型: {}", clientType);
            session.close(CloseStatus.POLICY_VIOLATION);
        }
    }

    // ==================== 消息处理入口 ====================

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        String sessionId = session.getId();
        String userName = sessionToUser.get(sessionId);

        if (userName == null) {
            log.error("未找到用户信息，sessionId: {}", sessionId);
            return;
        }

        InterviewContext context = contexts.get(userName);
        if (context == null) {
            log.error("未找到上下文，userName: {}", userName);
            return;
        }

        // 判断消息来源
        if (session.equals(context.getMobileSession())) {
            // 移动端发来的消息
            handleMobileMessage(context, message);
        } else if (session.equals(context.getUe5Session())) {
            // UE5端发来的消息
            handleUE5Message(context, message);
        } else {
            log.warn("未知来源的消息");
        }
    }

    // ==================== 移动端消息处理 ====================

    private void handleMobileMessage(InterviewContext context, WebSocketMessage<?> message) throws IOException {
        if (message instanceof TextMessage) {
            handleMobileText(context, (TextMessage) message);
        } else if (message instanceof BinaryMessage) {
            handleMobileBinary(context, (BinaryMessage) message);
        }
    }

    private void handleMobileText(InterviewContext context, TextMessage message) throws IOException {
        String payload = message.getPayload();
        log.info("收到移动端文本: {}", payload);

        JsonNode jsonNode = objectMapper.readTree(payload);
        String type = jsonNode.get("type").asText();

        // 如果UE5还没准备好，暂存消息
        if (!context.isUe5Ready()) {
            log.info("UE5未就绪，暂存消息: {}", type);
            context.addPendingMessage(message);

            // 如果是init消息，告诉移动端正在等待
            if ("init".equals(type)) {
                sendToMobile(context.getMobileSession(),
                        "{\"type\":\"waiting\",\"message\":\"正在等待数字人就绪...\"}");
            }
            return;
        }

        // UE5已就绪，正常转发
        if (context.getAiSession() == null) {
            log.error("AI会话不存在");
            return;
        }

        switch (type) {
            case "init":
            case "cv_turn_metrics":
            case "cv_metrics":
            case "text":
            case "end":
                context.getAiSession().sendMessage(message);
                log.info("已转发给AI: {}", type);
                break;
            default:
                log.warn("未知消息类型: {}", type);
                context.getAiSession().sendMessage(message);
        }
    }

    private void handleMobileBinary(InterviewContext context, BinaryMessage message) throws IOException {
        ByteBuffer buffer = message.getPayload();
        byte[] audioBytes = new byte[buffer.remaining()];
        buffer.get(audioBytes);

        log.info("收到移动端音频流，大小: {} bytes", audioBytes.length);

        if (audioBytes.length == 0) {
            log.error("音频数据为空！");
            return;
        }

        // 如果UE5没准备好，音频也可以暂存？通常音频不暂存，因为实时性要求高
        if (!context.isUe5Ready()) {
            log.warn("UE5未就绪，音频丢失");
            return;
        }

        // 转发给AI
        String base64Audio = Base64.getEncoder().encodeToString(audioBytes);
        String audioMessage = String.format(
                "{\"type\":\"audio\",\"audio_b64\":\"%s\"}", base64Audio
        );
        context.getAiSession().sendMessage(new TextMessage(audioMessage));
        log.info("音频已转发给AI");
    }

    // ==================== UE5端消息处理 ====================

    private void handleUE5Message(InterviewContext context, WebSocketMessage<?> message) {
        log.info("收到UE5消息: {}", message);
        // 暂时不需要处理UE5发来的消息
    }

    // ==================== 连接处理 ====================

    private void handleMobileConnection(WebSocketSession session, String userName) {
        // 创建上下文
        InterviewContext context = new InterviewContext();
        context.setMobileSession(session);
        context.setUserName(userName);
        context.setUe5Ready(false);

        contexts.put(userName, context);
        sessionToUser.put(session.getId(), userName);

        log.info("移动端连接成功，userName: {}", userName);

        // 连接AI服务
        connectToAIService(session, userName);
    }

    private void handleUE5Connection(WebSocketSession session, String userName) {
        InterviewContext context = contexts.get(userName);

        if (context == null) {
            log.error("未找到移动端上下文，userName: {}", userName);
            try {
                session.close(CloseStatus.POLICY_VIOLATION);
            } catch (IOException e) {
                log.error("关闭连接失败", e);
            }
            return;
        }

        // 如果已经有 UE5 连接并且是活跃的，直接拒绝新连接
        if (context.getUe5Session() != null && context.getUe5Session().isOpen()) {
            log.warn("已有 UE5 连接存在，拒绝新连接。当前连接ID: {}", context.getUe5Session().getId());
            try {
                // 先发个错误消息再关闭
                session.sendMessage(new TextMessage("{\"type\":\"error\",\"message\":\"已有数字人连接\"}"));
                session.close(CloseStatus.POLICY_VIOLATION.withReason("已有数字人连接，请勿重复连接"));
            } catch (IOException e) {
                log.error("关闭重复连接失败", e);
            }
            return;
        }
        // ===================================================

        // 保存UE5会话
        context.setUe5Session(session);
        context.setUe5Ready(true);
        sessionToUser.put(session.getId(), userName);

        log.info("UE5连接成功，userName: {}", userName);

        // 通知移动端：UE5已就绪
        sendToMobile(context.getMobileSession(),
                "{\"type\":\"ready\",\"message\":\"数字人已准备就绪，请开始面试\"}");

        // 处理暂存的消息
        processPendingMessages(context);
    }

    // ==================== AI服务连接 ====================

    private void connectToAIService(WebSocketSession mobileSession, String userName) {
        log.info("开始连接AI服务，userName: {}", userName);

        try {
            webSocketClient.doHandshake(
                    new AiWebSocketHandler(userName),
                    AI_WS_URL
            ).addCallback(
                    aiSession -> {
                        InterviewContext context = contexts.get(userName);
                        if (context != null) {
                            context.setAiSession(aiSession);
                            log.info("AI服务连接成功，userName: {}", userName);

                            // 通知移动端：AI已连接，等待UE5
                            sendToMobile(mobileSession,
                                    "{\"type\":\"ai_ready\",\"message\":\"AI服务已连接，等待数字人...\"}");
                        }
                    },
                    error -> {
                        log.error("AI服务连接失败，userName: {}", userName, error);
                        sendToMobile(mobileSession,
                                "{\"type\":\"error\",\"message\":\"AI服务连接失败\"}");
                    }
            );
        } catch (Exception e) {
            log.error("连接AI服务异常", e);
            sendToMobile(mobileSession, "{\"type\":\"error\",\"message\":\"AI服务连接异常\"}");
        }
    }

    // ==================== 暂存消息处理 ====================

    private void processPendingMessages(InterviewContext context) {
        if (context.getPendingMessages().isEmpty()) {
            log.info("没有暂存消息需要处理");
            return;
        }

        log.info("开始处理暂存消息，数量: {}", context.getPendingMessages().size());

        while (!context.getPendingMessages().isEmpty()) {
            TextMessage msg = context.getPendingMessages().poll();
            try {
                context.getAiSession().sendMessage(msg);
                log.info("暂存消息已发送到AI");
            } catch (IOException e) {
                log.error("发送暂存消息失败", e);
            }
        }
    }

    // ==================== AI端消息处理器（内部类） ====================

    private class AiWebSocketHandler implements WebSocketHandler {
        private final String userName;

        public AiWebSocketHandler(String userName) {
            this.userName = userName;
        }

        @Override
        public void afterConnectionEstablished(WebSocketSession aiSession) throws Exception {
            log.info("AI连接已建立，userName: {}", userName);
        }

        @Override
        public void handleMessage(WebSocketSession aiSession, WebSocketMessage<?> message) throws Exception {
            log.info("========== AI 端有消息返回，userName: {} ==========", userName);

            InterviewContext context = contexts.get(userName);
            if (context == null) {
                log.error("上下文不存在，userName: {}", userName);
                return;
            }

            if (message instanceof TextMessage) {
                handleAiText(context, (TextMessage) message);
            } else if (message instanceof BinaryMessage) {
                handleAiBinary(context, (BinaryMessage) message);
            }
        }

        private void handleAiText(InterviewContext context, TextMessage message) throws IOException {
            String payload = message.getPayload();
            log.info("收到AI文本: {}", payload);

            JsonNode root = objectMapper.readTree(payload);
            String type = root.get("type").asText();

            // 转发给移动端
           context.getMobileSession().sendMessage(new TextMessage(payload));
           log.info("已转发给移动端: {}", type);

            // 如果是report，保存到数据库
            if ("report".equals(type)) {
                JsonNode data = root.get("data");
                if (data != null) {
                    resumeService.saveInterviewRecord(data, context);
                    log.info("面试报告已保存");
                }
            }
        }

        private void handleAiBinary(InterviewContext context, BinaryMessage message) throws IOException {
            ByteBuffer buffer = message.getPayload();
            log.info("收到AI音频，大小: {} bytes", buffer.remaining());

            // 转发给UE5数字人
            if (context.isUe5Ready() && context.getUe5Session() != null) {
                context.getUe5Session().sendMessage(new BinaryMessage(buffer));
                log.info("音频已转发给UE5");
            } else {
                log.warn("UE5未就绪，音频丢失");
                // 也可以转发给移动端作为后备
                if (context.getMobileSession() != null) {
                    context.getMobileSession().sendMessage(new BinaryMessage(buffer));
                    log.info("音频已转发给移动端（后备）");
                }
            }
        }

        @Override
        public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
            log.error("AI连接错误，userName: {}", userName, exception);
        }

        @Override
        public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
            log.info("AI连接关闭，userName: {}, 状态: {}", userName, closeStatus);

            InterviewContext context = contexts.get(userName);
            if (context != null) {
                sendToMobile(context.getMobileSession(),
                        "{\"type\":\"ai_disconnected\",\"message\":\"AI服务断开\"}");
            }
        }

        @Override
        public boolean supportsPartialMessages() {
            return false;
        }
    }

    // ==================== 错误处理 ====================

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("WebSocket传输错误", exception);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        String sessionId = session.getId();
        String userName = sessionToUser.remove(sessionId);

        if (userName != null) {
            InterviewContext context = contexts.get(userName);
            if (context != null) {
                if (session.equals(context.getMobileSession())) {
                    log.info("移动端连接关闭，userName: {}", userName);
                    contexts.remove(userName);
                } else if (session.equals(context.getUe5Session())) {
                    log.info("UE5连接关闭，userName: {}", userName);
                    context.setUe5Ready(false);
                    context.setUe5Session(null);
                }
            }
        }

        log.info("连接关闭: {}, 状态: {}", sessionId, closeStatus);
    }

    @Override
    public boolean supportsPartialMessages() {
        return false;
    }

    // ==================== 工具方法 ====================

    private String extractParam(String query, String name) {
        if (query == null) return null;
        for (String pair : query.split("&")) {
            String[] kv = pair.split("=");
            if (kv.length == 2 && kv[0].equals(name)) {
                return kv[1];
            }
        }
        return null;
    }

    private void sendToMobile(WebSocketSession mobileSession, String message) {
        try {
            if (mobileSession != null && mobileSession.isOpen()) {
                mobileSession.sendMessage(new TextMessage(message));
            }
        } catch (IOException e) {
            log.error("发送消息到移动端失败", e);
        }
    }
}