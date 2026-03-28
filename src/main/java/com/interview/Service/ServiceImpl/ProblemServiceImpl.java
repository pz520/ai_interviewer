package com.interview.Service.ServiceImpl;

import com.interview.DTO.AiResponse;
import com.interview.DTO.ProblemDTO;
import com.interview.DTO.ProblemListData;
import com.interview.Service.ProblemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Collections;
import java.util.List;
@Slf4j
@Service
public class ProblemServiceImpl implements ProblemService {
    @Autowired
    private RestTemplate restTemplate;

    // AI端的地址，建议配置在application.yml中
    @Value("${ai.service.url.http}")
    private String aiBaseUrl;

    @Override
    public ProblemDTO getProblemById(String id) {
        String url = UriComponentsBuilder.fromHttpUrl(aiBaseUrl+"/api/problem/{id}")
                .buildAndExpand(id)
                .toUriString();

        AiResponse<ProblemDTO> aiResponse = null;
        try {
            ResponseEntity<AiResponse<ProblemDTO>> response = null;

            response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<AiResponse<ProblemDTO>>() {}
            );

            aiResponse = response.getBody();
        } catch (RestClientException e) {
            log.info("获取题目信息失败"+e.getMessage());
            return null;
        }

        if (aiResponse != null) {
            ProblemDTO problemDTO = (ProblemDTO) aiResponse.getData();
            return problemDTO;
        }else{
            return null;
        }
    }

    /**
     * 1. 获取题目列表（带知识点关键词标红）
     * 调用AI端：GET /api/questions/list?position=Java&page=1
     */
    public List<ProblemDTO> getProblemDTOList(String position, Integer pageNum) {
        // 1. 构建URL
        String url = UriComponentsBuilder.fromHttpUrl(aiBaseUrl + "/api/questions/list")
                .queryParam("position", position)
                .queryParam("pageNum", pageNum)
                .build()
                .toUriString();

        log.info("调用AI接口 - GET: {}", url);

        try {
            // 2. 发送GET请求，注意泛型处理
            //ResponseEntity可以接收状态码，响应体，响应头
            ResponseEntity<AiResponse<ProblemListData>> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,//请求体
                    new ParameterizedTypeReference<AiResponse<ProblemListData>>() {}
            );


            // 3. 处理响应
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                //如果是OK=200
                AiResponse<ProblemListData> aiResponse = response.getBody();
                if (aiResponse.getCode() == 200) {
                    return aiResponse.getData().getList();
                } else {
                    log.error("AI返回错误: {}", aiResponse.getMessage());
                }
            }
        } catch (RestClientException e) {
            log.error("调用AI接口失败", e);
            throw new RuntimeException("AI服务暂时不可用", e);
        }
        return Collections.emptyList();
    }


}

