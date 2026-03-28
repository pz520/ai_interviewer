package com.interview.DTO;

import lombok.Data;

import java.util.List;

// 题目列表数据
@Data
public class ProblemListData {
    private Integer total;
    private List<com.interview.DTO.ProblemDTO> list;
}
