package com.interview.Controller;

import com.interview.Service.DefinedHrService;
import com.interview.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@Slf4j
public class DefinedHrController {

    @Autowired
    private DefinedHrService definedHrService;


    @PostMapping("/config/custom_style")
    public Result definedHr(@RequestBody Map<String,Object> map){

        return Result.success(definedHrService.definedHr(map));

    }


}
