package com.interview.Service.ServiceImpl;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interview.DTO.SearRequestDTO;
import com.interview.Service.SearchService;

import com.interview.pojo.Result;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class SearchServiceImpl implements SearchService {

    private Map<String,Map<String,Map<String,Object>>> keywordMap = new HashMap<>();

    @Autowired
    private RestTemplate restTemplate;

    @Value("${ai.service.url.http}")
    private String baseUrl;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public JsonNode search(SearRequestDTO request){
        String uri = UriComponentsBuilder.fromHttpUrl(baseUrl+"/api/search")
                .queryParam("q", request.getQ())
                .queryParam("category", request.getCategory())
                .queryParam("track", request.getTrack())
                .queryParam("page", request.getPage())
                .queryParam("page_size", request.getPageSize())
                //.queryParam("with_summary", request.getWithSummary())
                .build()
                .encode(StandardCharsets.UTF_8)
                .toUriString();

        log.info("转发请求到AI端: {}", uri);
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));

        try{
            ResponseEntity<String> responseEntity = restTemplate.exchange(
                    uri,
                    HttpMethod.GET,
                    new HttpEntity<>(httpHeaders),
                    String.class
                    );
            log.info("AI端返回状态码: {}", responseEntity.getStatusCode());
            if (responseEntity.getStatusCode() == HttpStatus.OK && responseEntity.getBody() != null) {
                return objectMapper.readTree(responseEntity.getBody());
            } else {
                log.error("AI端返回错误: {}", responseEntity.getStatusCode());
                throw new RuntimeException("AI服务返回错误: " + responseEntity.getStatusCode());
            }
        } catch (Exception e) {
            //throw new RuntimeException(e);
            log.error("调用AI端失败", e);
            throw new RuntimeException("搜索服务暂时不可用", e);
        }
        }





    @Override
    public String getAnswer(Map<String, Object> map){
        String url = baseUrl+"/api/ask";
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String,Object>> request = new HttpEntity<>(map,httpHeaders);

        ResponseEntity<String> responseEntity = restTemplate.postForEntity(url,request, String.class);

        return responseEntity.getBody();

    }

    @Override
    public Map<String,Map<String, Object>> getQuestionList(String q,String category) {
        Map<String,Map<String,Object>> qMap = keywordMap.get(q+category);
        if (qMap!=null){
            return qMap;
        }

        String uri = UriComponentsBuilder.fromHttpUrl(baseUrl + "/api/search")
                .queryParam("q", q)
                .queryParam("category", category)
                .queryParam("track", "all")
                .queryParam("page", "1")
                .queryParam("page_size", "20")
                .queryParam("with_summary","true")
                .build()
                .encode(StandardCharsets.UTF_8)
                .toUriString();

        log.info("转发请求到AI端: {}", uri);
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));

        JsonNode j1;
        try {
            ResponseEntity<String> responseEntity = restTemplate.exchange(
                    uri,
                    HttpMethod.GET,
                    new HttpEntity<>(httpHeaders),
                    String.class
            );
            log.info("AI端返回状态码: {}", responseEntity.getStatusCode());
            if (responseEntity.getStatusCode() == HttpStatus.OK && responseEntity.getBody() != null) {
                j1 = objectMapper.readTree(responseEntity.getBody());

            } else {
                log.error("AI端返回错误: {}", responseEntity.getStatusCode());
                throw new RuntimeException("AI服务返回错误: " + responseEntity.getStatusCode());
            }
        } catch (Exception e) {
            //throw new RuntimeException(e);
            log.error("调用AI端失败", e);
            throw new RuntimeException("搜索服务暂时不可用", e);
        }
        JsonNode firstData = j1.path("data");

        JsonNode results = firstData.path("results");

        // 4. 如果 results 不存在或为空
        if (results.isMissingNode() || results.isEmpty()) {
            log.info("没有找到 results，检查 JSON 结构");
            // 打印一下看看

            log.info("完整响应: {}", j1);

        }
        //提取前端需要的知识库列表
        Map<String,Map<String, Object>> map = new HashMap<>();
        Map<String,Map<String, Object>> preMap = new HashMap<>();
        for (JsonNode item : results){
            Map<String, Object> titleItem = new HashMap<>();

            Map<String, Object> fullMap = objectMapper.convertValue(item, new TypeReference<Map<String, Object>>() {});

           preMap.put((String) fullMap.get("id"),fullMap);
            //完成列表字段摘取
            titleItem.put("id",item.get("id").asText());
            titleItem.put("title", item.get("title").asText());
            titleItem.put("all_tags", item.get("all_tags"));
            map.put(item.get("id").asText(),titleItem);
        }

        keywordMap.put(q+category,preMap);
        return map;


    }

    @Override
    public Result getById(String q, String category, String id){
        Map<String,Map<String,Object>> qMap = keywordMap.get(q+category);
        if (qMap==null){
            log.debug("出错！无该列表查询记录，qMap:{}",qMap);
            return Result.error("出错！无该列表查询记录");
        }


        Map<String,Object> item =  qMap.get(id);
        if (item==null){
            return Result.error("条目查找失败");
        }
        return Result.success(item);

    }

}
