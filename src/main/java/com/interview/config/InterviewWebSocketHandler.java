package com.interview.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.client.WebSocketClient;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import java.io.IOException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class InterviewWebSocketHandler implements WebSocketHandler {

    // AI服务的WebSocket地址（AI组员提供的）
    private static final String AI_WS_URL = "ws://127.0.0.1:8000/api/ws/interview";

    // 保存每个移动端会话对应的AI会话
    private final ConcurrentHashMap<String, WebSocketSession> mobileToAiSession = new ConcurrentHashMap<>();
    // 保存每个AI会话对应的移动端会话
    private final ConcurrentHashMap<String, WebSocketSession> aiToMobileSession = new ConcurrentHashMap<>();
    // 保存每个会话的面试状态
    private final ConcurrentHashMap<String, InterviewContext> interviewContexts = new ConcurrentHashMap<>();

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final WebSocketClient webSocketClient = new StandardWebSocketClient();

    @Override
    public void afterConnectionEstablished(WebSocketSession mobileSession) throws Exception {
        String sessionId = mobileSession.getId();
        log.info("移动端连接建立: {}", sessionId);

        // 创建面试上下文
        InterviewContext context = new InterviewContext();
        context.setMobileSessionId(sessionId);
        interviewContexts.put(sessionId, context);

        // 建立与AI服务的连接
        connectToAIService(mobileSession);
    }

    private void connectToAIService(WebSocketSession mobileSession) {
        String mobileSessionId = mobileSession.getId();

        try {
            webSocketClient.doHandshake(
                    new AiWebSocketHandler(mobileSessionId),
                    AI_WS_URL
            ).addCallback(
                    aiSession -> {
                        log.info("AI服务连接成功");
                        mobileToAiSession.put(mobileSessionId, aiSession);
                        aiToMobileSession.put(aiSession.getId(), mobileSession);

                        // 获取上下文
                        InterviewContext context = interviewContexts.get(mobileSessionId);
                        context.setAiSessionId(aiSession.getId());

                        // 通知移动端连接成功，等待发送init
                        sendToMobile(mobileSession, "{\"type\":\"connected\",\"message\":\"请发送init初始化面试\"}");
                    },
                    error -> {
                        log.error("AI服务连接失败", error);
                        sendToMobile(mobileSession, "{\"type\":\"error\",\"message\":\"AI服务连接失败\"}");
                    }
            );
        } catch (Exception e) {
            log.error("连接AI服务异常", e);
            sendToMobile(mobileSession, "{\"type\":\"error\",\"message\":\"AI服务连接异常\"}");
        }
    }

    @Override
    public void handleMessage(WebSocketSession mobileSession, WebSocketMessage<?> message) throws Exception {
        String mobileSessionId = mobileSession.getId();
        WebSocketSession aiSession = mobileToAiSession.get(mobileSessionId);
        InterviewContext context = interviewContexts.get(mobileSessionId);

        if (aiSession == null) {
            log.error("AI会话不存在");
            return;
        }

        if (message instanceof TextMessage) {
            // 处理文本消息（JSON）
            handleTextMessage(mobileSession, aiSession, context, (TextMessage) message);
        } else if (message instanceof BinaryMessage) {
            // 处理二进制消息（音频）
            handleBinaryMessage(mobileSession, aiSession, context, (BinaryMessage) message);
        }
    }

    /**
     * 处理文本消息（JSON）
     */
    private void handleTextMessage(WebSocketSession mobileSession, WebSocketSession aiSession,
                                   InterviewContext context, TextMessage message) throws IOException {
        String payload = message.getPayload();
        log.info("收到移动端消息: {}", payload);

        try {
            JsonNode jsonNode = objectMapper.readTree(payload);
            String type = jsonNode.get("type").asText();

            switch (type) {
                case "init":
                    // 1. 转发init到AI服务
                    aiSession.sendMessage(message);
                    // 2. 保存初始化信息到上下文
                    context.setInitData(payload);
                    log.info("面试初始化完成");
                    break;

                case "cv_metrics":
                    // CV实时帧指标（每500ms）
                    log.info("收到CV实时数据");
                    aiSession.sendMessage(message);
                    break;

                case "cv_turn_metrics":
                    // CV回合汇总
                    log.info("收到CV回合数据");
                    aiSession.sendMessage(message);
                    break;

                case "end":
                    // 结束面试
                    log.info("结束面试");
                    aiSession.sendMessage(message);
                    break;

                case "text":
                    // 文字回答（与audio二选一）
                    log.info("收到文字回答: {}", jsonNode.get("text").asText());
                    aiSession.sendMessage(message);
                    break;

                default:
                    log.warn("未知消息类型: {}", type);
                    aiSession.sendMessage(message);
            }
        } catch (Exception e) {
            log.error("处理文本消息失败", e);
            // 如果不是JSON或出错，直接转发
            aiSession.sendMessage(message);
        }
    }

    /**
     * 处理二进制消息（音频）
     * 注意：AI文档要求音频是WAV格式的base64，但前端可以直接发base64字符串
     * 如果前端发的是二进制，需要转成base64再发给AI
     */
    private void handleBinaryMessage(WebSocketSession mobileSession, WebSocketSession aiSession,
                                     InterviewContext context, BinaryMessage message) throws IOException {
        ByteBuffer buffer = message.getPayload();
        byte[] audioBytes = new byte[buffer.remaining()];
        buffer.get(audioBytes);

        log.info("收到音频流，大小: {} bytes", audioBytes.length);

        // 方案A：如果AI要求直接发二进制（但文档写的是base64）
        // aiSession.sendMessage(message);

        // 方案B：将二进制转成base64，按AI文档格式发送
        String base64Audio = Base64.getEncoder().encodeToString(audioBytes);
        String audioMessage = String.format(
                "{\"type\":\"audio\",\"audio_b64\":\"%s\"}", base64Audio
        );

        aiSession.sendMessage(new TextMessage(audioMessage));
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("WebSocket传输错误", exception);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        String sessionId = session.getId();
        log.info("连接关闭: {}, 状态: {}", sessionId, closeStatus);

        // 清理资源
        WebSocketSession aiSession = mobileToAiSession.remove(sessionId);
        if (aiSession != null && aiSession.isOpen()) {
            aiSession.close();
            aiToMobileSession.remove(aiSession.getId());
        }
        interviewContexts.remove(sessionId);
    }

    @Override
    public boolean supportsPartialMessages() {
        return false;
    }

    private void sendToMobile(WebSocketSession mobileSession, String message) {
        try {
            if (mobileSession.isOpen()) {
                mobileSession.sendMessage(new TextMessage(message));
            }
        } catch (IOException e) {
            log.error("发送消息到移动端失败", e);
        }
    }

    /**
     * AI服务的WebSocket处理器
     */
    private class AiWebSocketHandler implements WebSocketHandler {

        private final String mobileSessionId;

        public AiWebSocketHandler(String mobileSessionId) {
            this.mobileSessionId = mobileSessionId;
        }

        @Override
        public void afterConnectionEstablished(WebSocketSession aiSession) throws Exception {
            log.info("AI连接已建立");
        }

        @Override
        public void handleMessage(WebSocketSession aiSession, WebSocketMessage<?> message) throws Exception {
            WebSocketSession mobileSession = aiToMobileSession.get(aiSession.getId());
            if (mobileSession == null || !mobileSession.isOpen()) {
                log.error("移动端会话不存在");
                return;
            }

            if (message instanceof TextMessage) {
                // AI返回的JSON结果（eval, speech_analysis, fusion等）
                String payload = ((TextMessage) message).getPayload();
                log.info("收到AI结果: {}", payload);

                // 可以在这里解析并保存数据到数据库
                processAIResult(payload, mobileSessionId);

                // 转发给移动端
                mobileSession.sendMessage(new TextMessage(payload));

            } else if (message instanceof BinaryMessage) {
                // AI返回的TTS音频流
                ByteBuffer buffer = ((BinaryMessage) message).getPayload();
                log.info("收到AI返回音频，大小: {} bytes", buffer.remaining());

                // 直接转发给移动端播放
                mobileSession.sendMessage(new BinaryMessage(buffer));
            }
        }

        /**
         * 处理AI返回的7项数据
         */
        private void processAIResult(String jsonResult, String sessionId) {
            try {
                JsonNode root = objectMapper.readTree(jsonResult);

                // AI返回的各项数据
                JsonNode eval = root.get("eval");                    // 雷达图打分
                JsonNode speechAnalysis = root.get("speech_analysis"); // 语音分析
                JsonNode fusion = root.get("fusion");                 // 情绪画像
                JsonNode hireProbability = root.get("hire_probability"); // 录取概率
                JsonNode challengeProgress = root.get("challenge_progress"); // 挑战进度
                JsonNode hint = root.get("hint");                     // 提问提示

                log.info("面试 {} 雷达图: {}", sessionId, eval);

                // TODO: 保存到数据库
                // saveToDatabase(sessionId, eval, speechAnalysis, ...);

            } catch (Exception e) {
                log.error("解析AI结果失败", e);
            }
        }

        @Override
        public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
            log.error("AI连接错误", exception);
        }

        @Override
        public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
            log.info("AI连接关闭");

            // 通知移动端
            WebSocketSession mobileSession = aiToMobileSession.get(session.getId());
            if (mobileSession != null && mobileSession.isOpen()) {
                sendToMobile(mobileSession, "{\"type\":\"disconnected\",\"message\":\"AI服务断开\"}");
            }

            aiToMobileSession.remove(session.getId());
            mobileToAiSession.remove(mobileSessionId);
            interviewContexts.remove(mobileSessionId);
        }

        @Override
        public boolean supportsPartialMessages() {
            return false;
        }
    }

    /**
     * 面试上下文（保存每个会话的状态）
     */
    private static class InterviewContext {
        private String mobileSessionId;
        private String aiSessionId;
        private String initData;
        private boolean initialized = false;

        // getters and setters
        public String getMobileSessionId() { return mobileSessionId; }
        public void setMobileSessionId(String mobileSessionId) { this.mobileSessionId = mobileSessionId; }

        public String getAiSessionId() { return aiSessionId; }
        public void setAiSessionId(String aiSessionId) { this.aiSessionId = aiSessionId; }

        public String getInitData() { return initData; }
        public void setInitData(String initData) {
            this.initData = initData;
            this.initialized = true;
        }

        public boolean isInitialized() { return initialized; }
    }
}