package com.interview.Service.ServiceImpl;

import com.interview.Service.DefinedHrService;
import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class DefinedHrServiceImpl implements DefinedHrService {
    @Autowired
    private RestTemplate restTemplate;

    @Value("${ai.service.url.http}")
    private String baseUrl;



    @Override
    public ResponseEntity<String> definedHr(Map<String,Object> map) {
        //拼接url
        String URL = baseUrl+"/api/config/custom_style";
        //设置请求头及格式
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        //组装请求体
        HttpEntity<Map<String,Object>> request = new HttpEntity<>(map,httpHeaders);
        ResponseEntity<String> responseEntity= restTemplate.postForEntity(URL,request, String.class);

        return responseEntity;
    }
}
