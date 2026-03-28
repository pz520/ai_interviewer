package com.interview.DTO;

import lombok.Data;
import java.util.List;

// AI端统一响应格式
@Data
public class AiResponse<T> {
    private Integer code;
    private String message;
    private T data;
}

