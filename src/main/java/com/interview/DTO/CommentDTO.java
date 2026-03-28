package com.interview.DTO;

import lombok.Data;

@Data
public class CommentDTO {
    private Integer postId;
    private Integer parentId;   // 回复时填父评论ID
    private String userId;
    private String content;
}
