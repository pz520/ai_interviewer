package com.interview.DTO;

import lombok.Data;
import java.util.List;
import java.util.Map;

// 最外层响应
@Data
public class SearchResponse {
    private Integer code;
    private String msg;
    private SearchData data;
}

