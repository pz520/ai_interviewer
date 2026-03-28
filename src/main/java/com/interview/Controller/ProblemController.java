package com.interview.Controller;

import com.interview.DTO.AiResponse;
import com.interview.DTO.ProblemDTO;
import com.interview.DTO.ProblemListData;
import com.interview.Service.CareerService;
import com.interview.Service.ProblemService;
import com.interview.pojo.Career;
import com.interview.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/Problem")
@RestController
public class ProblemController{


    @Autowired
    private ProblemService problemService;

    @GetMapping("/list")
    public Result getProblemList(@RequestParam String position,@RequestParam(defaultValue="1") Integer pageNum){
        try {
            List<ProblemDTO> ProblenDTOList = problemService.getProblemDTOList(position,pageNum);
            return Result.success(ProblenDTOList);
        } catch (Exception e) {
            log.info("获取题目列表失败"+e.getMessage());
            return Result.error("获取题目列表失败");
        }
    }

    @GetMapping("/problem")
    public Result getProblemById(@RequestParam String id){

        ProblemDTO problemDTO = problemService.getProblemById(id);
        if(problemDTO==null){
            return Result.error("获取信息失败");
        }
        return Result.success(problemDTO);
    }


}

