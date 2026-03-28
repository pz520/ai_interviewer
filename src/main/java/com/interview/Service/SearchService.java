package com.interview.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.interview.DTO.SearRequestDTO;
import com.interview.pojo.Result;

import java.util.List;
import java.util.Map;

public interface SearchService {
    JsonNode search(SearRequestDTO request);



    String getAnswer(Map<String, Object> map);

    Map<String,Map<String, Object>> getQuestionList(String q,String category);

    Result getById(String q, String category, String id);
}
