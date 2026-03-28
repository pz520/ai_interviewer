package com.interview.Service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.interview.DTO.PostDTO;
import com.interview.pojo.Post;
import com.interview.pojo.Result;

public interface PostService {
    Result createPost(PostDTO dto);
    Result deletePost(Integer id, String userId);
    Result updatePost(Integer id, PostDTO dto);
    Result getPost(Integer id);
    Result listPosts(Integer page, Integer size);
    Result searchPosts(String keyword, Integer page, Integer size);

    Result likePost(String userId, String postId);
}
