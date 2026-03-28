package com.interview.Service.ServiceImpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.DTO.CommentDTO;
import com.interview.Mapper.CommentMapper;
import com.interview.Mapper.PostMapper;
import com.interview.Service.CommentService;
import com.interview.pojo.Comment;
import com.interview.pojo.Post;
import com.interview.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private PostMapper postMapper;

    @Override
    public Result createComment(CommentDTO dto) {
        if (dto.getPostId() == null) {
            return Result.error("帖子ID不能为空");
        }
        if (dto.getContent() == null || dto.getContent().trim().isEmpty()) {
            return Result.error("评论内容不能为空");
        }
        if (dto.getUserId() == null || dto.getUserId().trim().isEmpty()) {
            return Result.error("用户ID不能为空");
        }

        // 检查帖子是否存在
        Post post = postMapper.selectById(dto.getPostId());
        if (post == null || post.getStatus() == 0) {
            return Result.error("帖子不存在");
        }

        Comment comment = new Comment();
        comment.setPostId(dto.getPostId());
        comment.setUserId(dto.getUserId());
        comment.setContent(dto.getContent().trim());
        //comment.setLikeCount(0);
        comment.setStatus(1);
        comment.setCreateTime(LocalDateTime.now());

        commentMapper.insert(comment);

        // 帖子评论数+1
        post.setCommentCount(post.getCommentCount() + 1);
        postMapper.updateById(post);

        return Result.success(comment);
    }

    @Override
    public Result deleteComment(Integer id, String userId) {
        Comment comment = commentMapper.selectById(id);
        if (comment == null || comment.getStatus() == 0) {
            return Result.error("评论不存在");
        }
        if (!comment.getUserId().equals(userId)) {
            return Result.error("只能删除自己的评论");
        }

        // 软删除
        comment.setStatus(0);
        commentMapper.updateById(comment);

        // 帖子评论数-1
        Post post = postMapper.selectById(comment.getPostId());
        if (post != null && post.getCommentCount() > 0) {
            post.setCommentCount(post.getCommentCount() - 1);
            postMapper.updateById(post);
        }

        return Result.success("删除成功");
    }

    @Override
    public Result replyComment(CommentDTO dto) {
        if (dto.getParentId() == null) {
            return Result.error("父评论ID不能为空");
        }

        // 检查父评论是否存在
        Comment parent = commentMapper.selectById(dto.getParentId());
        if (parent == null || parent.getStatus() == 0) {
            return Result.error("被回复的评论不存在");
        }

        // 用父评论的 postId
        dto.setPostId(parent.getPostId());
        return createComment(dto);
    }

    @Override
    public Result listComments(Integer postId, Integer page, Integer size) {
        if (postId == null) {
            return Result.error("帖子ID不能为空");
        }
        if (page == null || page < 1) page = 1;
        if (size == null || size < 1) size = 10;

        Page<Comment> pageObj = new Page<>(page, size);
        QueryWrapper<Comment> wrapper = new QueryWrapper<>();
        wrapper.eq("post_id", postId)
               .eq("status", 1)
               .orderByAsc("create_time");

        IPage<Comment> result = commentMapper.selectPage(pageObj, wrapper);
        return Result.success(result);
    }
}
