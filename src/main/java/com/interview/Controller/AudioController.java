package com.interview.Controller;


import com.interview.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
@RequestMapping("/Audio")
public class AudioController {


    public Result processAudio(
            //接收音频和用户名字和面试id
            @RequestParam("audio") MultipartFile audioFile,
            @RequestParam("user_id") String userId,
            @RequestParam("interview_id") String interviewId
    ){
        //日志记录收到音频
        log.info("收到音频，userId:{},interviewId:{}",userId,interviewId);

        //把音频传给ai端同学



    }
}
