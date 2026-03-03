package com.interview.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@TableName("position")
@NoArgsConstructor
@AllArgsConstructor
public class Position {
    private String id;
    private String positionName;
    private String city;
    private String companyName;
    private String salary;



}
