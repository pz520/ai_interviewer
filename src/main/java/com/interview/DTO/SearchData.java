package com.interview.DTO;

import lombok.Data;

// 内层 data
@Data
public class SearchData {
    private Integer code;
    private String msg;
    private ResultData data;  // 这里注意：AI端返回的 data 字段名也是 "data"
}
