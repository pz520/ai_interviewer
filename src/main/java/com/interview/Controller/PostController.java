package com.interview.Controller;

import com.interview.DTO.PostDTO;
import com.interview.Service.PostService;
import com.interview.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Post")
public class PostController {

    @Autowired
    private PostService postService;

    /**
     * 发布帖子
     * POST /post/create
     */
    @PostMapping("/create")
    public Result create(@RequestBody PostDTO dto) {
        return postService.createPost(dto);
    }

    /**
     * 删除帖子 (仅自己)
     * DELETE /post/{id}/delete?userId=xxx
     */
    @DeleteMapping("/{id}/delete")
    public Result delete(@PathVariable Integer id,
                         @RequestParam String userId) {
        return postService.deletePost(id, userId);
    }

    /**
     * 编辑帖子
     * PUT /post/{id}/update
     */
    @PutMapping("/{id}/update")
    public Result update(@PathVariable Integer id,
                         @RequestBody PostDTO dto) {
        return postService.updatePost(id, dto);
    }

    /**
     * 帖子详情
     * GET /post/{id}
     */
    @GetMapping("/{id}")
    public Result detail(@PathVariable Integer id) {
        return postService.getPost(id);
    }

    /**
     * 帖子列表 (分页+排序)
     * GET /post/list?page=1&size=10&sort=new|hot
     */
    @GetMapping("/list")
    public Result list(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size
                      ) {
        return postService.listPosts(page, size);
    }

    /**
     * 搜索帖子
     * GET /post/search?keyword=xxx&page=1&size=10
     */
    @GetMapping("/search")
    public Result search(@RequestParam String keyword,
                         @RequestParam(defaultValue = "1") Integer page,
                         @RequestParam(defaultValue = "10") Integer size) {
        return postService.searchPosts(keyword, page, size);
    }

    /**
     * 点赞帖子 PUT /Post/like?userId=1
     */
    @PutMapping("/like")
    public Result like(@RequestParam String userId,
                       @RequestParam String postId){
        return postService.likePost(userId,postId);

    }
}
