package com.interview.Controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.interview.DTO.SearRequestDTO;
import com.interview.Service.SearchService;
import com.interview.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@Slf4j

public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping("/search")
    public Result search(@RequestBody SearRequestDTO requestDTO){
        log.info("收到搜索请求: {}", requestDTO);

        // 校验搜索词不能为空
        if (requestDTO.getQ() == null || requestDTO.getQ().trim().isEmpty()) {
            return Result.error("搜索词不能为空");
        }

        try {
             //调用服务层转发给AI端
             JsonNode aiResponse = searchService.search(requestDTO);
                    return Result.success(aiResponse);
            } catch (Exception e) {
                    log.error("搜索失败", e);
                    return Result.error("搜索服务暂时不可用");
            }
    }

    @GetMapping("/search/list")
    public Result getQuestionList(@RequestParam String q,@RequestParam String category){

        Map<String,Map<String,Object>> map = searchService.getQuestionList(q,category);

        return Result.success(map);
    }


    @GetMapping("/search/item")
    public Result getItemById(@RequestParam String q,
                              @RequestParam String category,
                              @RequestParam String id)
    {
        return searchService.getById(q,category,id);

    }




}