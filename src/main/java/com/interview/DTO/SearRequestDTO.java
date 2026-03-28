package com.interview.DTO;

import lombok.Data;

@Data
public class SearRequestDTO {
    private String q;               // 搜索词（必填）
    private String category = "all"; // 数据类型，默认all
    private String track = "all";    // 岗位方向，默认all
    private Integer page = 1;         // 页码，默认1
    private Integer pageSize = 10;    // 每页条数，默认10
    private Boolean withSummary = true; // 是否生成摘要，默认true
}

