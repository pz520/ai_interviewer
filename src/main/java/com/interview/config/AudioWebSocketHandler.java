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
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class AudioWebSocketHandler implements WebSocketHandler {

    // AI服务的WebSocket地址（AI组员提供的）
    private static final String AI_WS_URL = "ws://127.0.0.1:8000/api/ws/interview";

    // 保存每个移动端会话对应的AI会话
    private final ConcurrentHashMap<String, WebSocketSession> mobileToAiSession = new ConcurrentHashMap<>();
    // 保存每个AI会话对应的移动端会话（双向映射）
    private final ConcurrentHashMap<String, WebSocketSession> aiToMobileSession = new ConcurrentHashMap<>();

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final WebSocketClient webSocketClient = new StandardWebSocketClient();

    @Override
    public void afterConnectionEstablished(WebSocketSession mobileSession) throws Exception {
        String sessionId = mobileSession.getId();
        log.info("移动端连接建立: {}", sessionId);

        // 1. 从移动端连接中获取参数（userId, interviewId等）
        // 这些参数可以通过连接URL传递，比如：ws://your-server/ws/interview?userId=123&interviewId=456
        URI uri = mobileSession.getUri();
        String query = uri.getQuery();
        log.info("连接参数: {}", query);

        // 2. 建立与AI服务的连接
        connectToAIService(mobileSession);
    }

    /**
     * 连接到AI服务
     */
    private void connectToAIService(WebSocketSession mobileSession) {
        String mobileSessionId = mobileSession.getId();

        try {
            // 创建AI服务的WebSocket连接
            webSocketClient.doHandshake(
                    new AiWebSocketHandler(mobileSessionId),  // AI消息处理器
                    AI_WS_URL
            ).addCallback(
                    aiSession -> {
                        // 连接成功
                        log.info("AI服务连接成功，mobileSessionId: {}", mobileSessionId);

                        // 保存双向映射
                        mobileToAiSession.put(mobileSessionId, aiSession);
                        aiToMobileSession.put(aiSession.getId(), mobileSession);

                        // 通知移动端连接成功
                        sendToMobile(mobileSession, "{\"type\":\"connected\",\"message\":\"已连接到AI面试服务\"}");
                    },
                    error -> {
                        // 连接失败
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

        if (aiSession == null) {
            log.error("AI会话不存在，mobileSessionId: {}", mobileSessionId);
            return;
        }

        // 根据消息类型处理
        if (message instanceof TextMessage) {
            // 文本消息（可能是控制指令、文本回答等）
            handleTextMessage(mobileSession, aiSession, (TextMessage) message);

        } else if (message instanceof BinaryMessage) {
            // 二进制消息（音频流）
            handleBinaryMessage(mobileSession, aiSession, (BinaryMessage) message);
        }
    }

    /**
     * 处理文本消息
     */
    private void handleTextMessage(WebSocketSession mobileSession, WebSocketSession aiSession,
                                   TextMessage message) throws IOException {
        String payload = message.getPayload();
        log.info("收到移动端文本: {}", payload);

        try {
            // 解析JSON，可以添加一些业务逻辑
            JsonNode jsonNode = objectMapper.readTree(payload);
            String type = jsonNode.has("type") ? jsonNode.get("type").asText() : "unknown";

            switch (type) {
                case "start_interview":
                    // 开始面试，可以记录到数据库
                    log.info("开始面试");
                    break;
                case "end_interview":
                    // 结束面试
                    log.info("结束面试");
                    break;
                case "answer":
                    // 文本回答
                    log.info("文本回答: {}", jsonNode.get("content").asText());
                    break;
                default:
                    log.info("未知消息类型: {}", type);
            }

            // 转发给AI服务
            aiSession.sendMessage(message);

        } catch (Exception e) {
            log.error("处理文本消息失败", e);
            // 如果不是JSON，直接转发
            aiSession.sendMessage(message);
        }
    }

    /**
     * 处理二进制消息（音频流）
     */
    private void handleBinaryMessage(WebSocketSession mobileSession, WebSocketSession aiSession,
                                     BinaryMessage message) throws IOException {
        ByteBuffer buffer = message.getPayload();
        log.info("收到移动端音频流，大小: {} bytes", buffer.remaining());

        // 直接转发给AI服务
        aiSession.sendMessage(message);
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("WebSocket传输错误", exception);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        String sessionId = session.getId();
        log.info("连接关闭: {}, 状态: {}", sessionId, closeStatus);

        // 清理映射关系，关闭对应的AI连接
        WebSocketSession aiSession = mobileToAiSession.remove(sessionId);
        if (aiSession != null && aiSession.isOpen()) {
            aiSession.close();
            aiToMobileSession.remove(aiSession.getId());
        }
    }

    @Override
    public boolean supportsPartialMessages() {
        return false;  // 不支持部分消息，每次都是完整消息
    }

    /**
     * 发送消息到移动端
     */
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
            log.info("AI连接已建立，mobileSessionId: {}, aiSessionId: {}",
                    mobileSessionId, aiSession.getId());
        }

        @Override
        public void handleMessage(WebSocketSession aiSession, WebSocketMessage<?> message) throws Exception {
            // 获取对应的移动端会话
            WebSocketSession mobileSession = aiToMobileSession.get(aiSession.getId());
            if (mobileSession == null || !mobileSession.isOpen()) {
                log.error("移动端会话不存在或已关闭");
                return;
            }

            // 根据消息类型转发
            if (message instanceof TextMessage) {
                // AI返回的文本结果（eval, speech_analysis, fusion等）
                String payload = ((TextMessage) message).getPayload();
                log.info("收到AI返回结果: {}", payload);

                // 可以在这里解析和处理AI返回的7项数据
                processAIResult(payload);

                // 转发给移动端
                mobileSession.sendMessage(new TextMessage(payload));

            } else if (message instanceof BinaryMessage) {
                // AI返回的TTS音频流
                ByteBuffer buffer = ((BinaryMessage) message).getPayload();
                log.info("收到AI返回音频流，大小: {} bytes", buffer.remaining());

                // 可以在这里加一些处理，比如保存音频流

                // 转发给移动端
                mobileSession.sendMessage(new BinaryMessage(buffer));
            }
        }

        /**
         * 处理AI返回的7项数据
         */
        private void processAIResult(String jsonResult) {
            try {
                JsonNode root = objectMapper.readTree(jsonResult);

                // 解析7项数据
                JsonNode eval = root.get("eval");                    // 雷达图打分
                JsonNode speechAnalysis = root.get("speech_analysis"); // 语音分析
                JsonNode fusion = root.get("fusion");                 // 情绪画像
                JsonNode hireProbability = root.get("hire_probability"); // 录取概率
                JsonNode challengeProgress = root.get("challenge_progress"); // 挑战进度
                JsonNode hint = root.get("hint");                     // 提问提示
                // TTS流是单独的二进制消息，不在这里

                // 可以存入数据库
                log.info("雷达图打分: {}", eval);
                log.info("录取概率: {}", hireProbability);

                // 这里可以调用Service层保存到数据库
                // saveAnalysisResult(mobileSessionId, eval, speechAnalysis, ...);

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
            log.info("AI连接关闭，mobileSessionId: {}", mobileSessionId);

            // 通知移动端AI服务断开
            WebSocketSession mobileSession = aiToMobileSession.get(session.getId());
            if (mobileSession != null && mobileSession.isOpen()) {
                sendToMobile(mobileSession, "{\"type\":\"disconnected\",\"message\":\"AI服务断开连接\"}");
            }

            // 清理映射
            aiToMobileSession.remove(session.getId());
            mobileToAiSession.remove(mobileSessionId);
        }

        @Override
        public boolean supportsPartialMessages() {
            return false;
        }
    }

}
