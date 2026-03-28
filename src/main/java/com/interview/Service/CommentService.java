package com.interview.Service;

import com.interview.DTO.CommentDTO;
import com.interview.pojo.Result;

public interface CommentService {
    Result createComment(CommentDTO dto);
    Result deleteComment(Integer id, String userId);
    Result replyComment(CommentDTO dto);
    Result listComments(Integer postId, Integer page, Integer size);
}
