package com.interview.DTO;

import lombok.Data;

import java.util.List;

// 题目详情
@Data
public class ProblemDTO {
    private String id;
    private String title;
    private String content;
    private List<String> keywords;
    private Integer difficulty;
}
