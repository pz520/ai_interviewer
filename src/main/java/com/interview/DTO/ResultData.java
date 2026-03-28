package com.interview.DTO;

import lombok.Data;

import java.util.List;
import java.util.Map;

// 实际数据
@Data
public class ResultData {
    private Integer total;
    private Integer page;
    private Integer pageSize;  // 注意：AI端用的是 page_size，但 JSON 里是 page_size
    private List<KnowledgeItem> results;
    private Map<String, Integer> facets;
    private Map<String, Object> tagFacets;
    private String summary;
}
