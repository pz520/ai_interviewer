package com.interview.Controller;

import com.interview.DTO.CommentDTO;
import com.interview.Service.CommentService;
import com.interview.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 发表评论
     * POST /comment/create
     */
    @PostMapping("/create")
    public Result create(@RequestBody CommentDTO dto) {
        return commentService.createComment(dto);
    }

    /**
     * 删除评论 (仅自己)
     * DELETE /comment/{id}/delete?userId=xxx
     */
    @DeleteMapping("/{id}/delete")
    public Result delete(@PathVariable Integer id,
                         @RequestParam String userId) {
        return commentService.deleteComment(id, userId);
    }

    /**
     * 回复评论
     * POST /comment/reply
     */
    @PostMapping("/reply")
    public Result reply(@RequestBody CommentDTO dto) {

        return commentService.replyComment(dto);
    }

    /**
     * 评论列表 (分页)
     * GET /comment/list?postId=xxx&page=1&size=10
     */
    @GetMapping("/list")
    public Result list(@RequestParam Integer postId,
                       @RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size) {
        return commentService.listComments(postId, page, size);
    }
}
