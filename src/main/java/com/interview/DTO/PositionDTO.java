package com.interview.DTO;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@TableName("position")
@NoArgsConstructor
@AllArgsConstructor

public class PositionDTO {
    private String id;
    private String positionName;
    private String city;
    private String companyName;
    private String salary;
    private Integer page;
    private Integer pageNum;

}
