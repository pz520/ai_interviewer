package com.interview.Controller;

import com.interview.Service.CareerService;
import com.interview.Service.ProblemService;
import com.interview.pojo.Career;
import com.interview.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Slf4j
@RequestMapping("/Problem")
@RestController
public class ProblemController{

    String AI_PROBLEM_URL = "";
    String AI_COMMENT_URL = "";

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/list")
    public Result getProblemList(@RequestParam Map<String,Object> params){


        return null;
    }


}

