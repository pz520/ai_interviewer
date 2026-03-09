package com.interview.Controller;


import com.interview.Service.CareerService;
import com.interview.pojo.Career;
import com.interview.pojo.Result;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequestMapping("/Career")
@RestController
public class CareerController {

    @Autowired
    private CareerService careerService;

    @GetMapping
    public Result getCareerByName(@RequestParam String careerName){


        Career career = careerService.getCareer(careerName);
        if(career!=null) {
            return Result.success(career);
        }else {
            return Result.error("未查询到该职业");
        }
    }
}
