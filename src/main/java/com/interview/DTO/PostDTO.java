package com.interview.DTO;

import lombok.Data;

@Data
public class PostDTO {
    private String userId;
    private String title;
    private String content;
    //private String images;  // 图片URL,逗号分隔
}
