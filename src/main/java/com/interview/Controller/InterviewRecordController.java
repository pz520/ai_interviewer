package com.interview.Controller;

import com.interview.Service.InterviewRecordService;
import com.interview.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class InterviewRecordController {

    @Autowired
    private InterviewRecordService interviewRecordService;

    @GetMapping("/interview_record")
    public Result getInterviewRecord(@RequestParam String userName){
        return interviewRecordService.getInterviewRecordByUserName(userName);
    }
}
