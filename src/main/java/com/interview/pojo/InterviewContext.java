package com.interview.pojo;

import lombok.Data;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Data
public class InterviewContext {
    private WebSocketSession mobileSession;
    private WebSocketSession ue5Session;
    private WebSocketSession aiSession;

    private String userName;
    private String interviewId;
    private String initData;

    // UE5是否就绪
    private boolean ue5Ready = false;

    // 消息队列：暂存UE5就绪前的消息
    private final Queue<TextMessage> pendingMessages = new ConcurrentLinkedQueue<>();

    public void addPendingMessage(TextMessage message) {
        pendingMessages.offer(message);
    }


}