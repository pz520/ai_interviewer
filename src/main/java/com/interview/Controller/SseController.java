package com.interview.Controller;

import com.interview.Service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Controller
public class SseController {

    @Autowired
    private SearchService searchService;

    @PostMapping(value = "/ai/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamAnswer(@RequestBody Map<String, Object> request) {


        SseEmitter emitter = new SseEmitter(60000L);

        CompletableFuture.runAsync(() -> {
            try {
                String fullAnswer = searchService.getAnswer(request);

                for (int i = 0; i < fullAnswer.length(); i++) {
                    String chunk = String.valueOf(fullAnswer.charAt(i));
                    emitter.send(SseEmitter.event().data(chunk));
                    Thread.sleep(50);
                }
                emitter.send(SseEmitter.event().data("[DONE]"));
                emitter.complete();
            } catch (Exception e) {
                emitter.completeWithError(e);
            }
        });

        return emitter;
    }
}