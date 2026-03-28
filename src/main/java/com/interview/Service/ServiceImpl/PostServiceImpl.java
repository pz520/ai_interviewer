package com.interview.Service.ServiceImpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.DTO.PostDTO;
import com.interview.Mapper.PostMapper;
import com.interview.Service.PostService;
import com.interview.pojo.Post;
import com.interview.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostMapper postMapper;

    @Override
    public Result createPost(PostDTO dto) {
        if (dto.getTitle() == null || dto.getTitle().trim().isEmpty()) {
            return Result.error("标题不能为空");
        }
        if (dto.getUserId() == null || dto.getUserId().trim().isEmpty()) {
            return Result.error("用户ID不能为空");
        }

        Post post = new Post();
        post.setUserId(dto.getUserId());
        post.setTitle(dto.getTitle().trim());
        post.setContent(dto.getContent());
        //post.setImages(dto.getImages());
//        post.setViewCount(0);
//        post.setLikeCount(0);
        post.setCommentCount(0);
        post.setStatus(1);
        post.setCreateTime(LocalDateTime.now());
        post.setUpdateTime(LocalDateTime.now());

        postMapper.insert(post);
        return Result.success(post);
    }

    @Override
    public Result deletePost(Integer id, String userId) {
        Post post = postMapper.selectById(id);
        if (post == null || post.getStatus() == 0) {
            return Result.error("帖子不存在");
        }
        if (!post.getUserId().equals(userId)) {
            return Result.error("只能删除自己的帖子");
        }
        // 软删除
        post.setStatus(0);
        postMapper.updateById(post);
        return Result.success("删除成功");
    }

    @Override
    public Result updatePost(Integer id, PostDTO dto) {
        Post post = postMapper.selectById(id);
        if (post == null || post.getStatus() == 0) {
            return Result.error("帖子不存在");
        }
        if (!post.getUserId().equals(dto.getUserId())) {
            return Result.error("只能编辑自己的帖子");
        }

        if (dto.getTitle() != null && !dto.getTitle().trim().isEmpty()) {
            post.setTitle(dto.getTitle().trim());
        }
        if (dto.getContent() != null) {
            post.setContent(dto.getContent());
        }
//        if (dto.getImages() != null) {
//            post.setImages(dto.getImages());
//        }
        post.setUpdateTime(LocalDateTime.now());

        postMapper.updateById(post);
        return Result.success(post);
    }

    @Override
    public Result getPost(Integer id) {
        Post post = postMapper.selectById(id);
        if (post == null || post.getStatus() == 0) {
            return Result.error("帖子不存在");
        }
        // 浏览数+1
        //post.setViewCount(post.getViewCount() + 1);
        postMapper.updateById(post);
        return Result.success(post);
    }

    @Override
    public Result listPosts(Integer page, Integer size) {
        if (page == null || page < 1) page = 1;
        if (size == null || size < 1) size = 10;

        Page<Post> pageObj = new Page<>(page, size);
        QueryWrapper<Post> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1);

        // 排序: hot=最热(按点赞), 默认=最新(按时间)
        /*if ("hot".equals(sort)) {
            wrapper.orderByDesc("like_count");
        } else {
            wrapper.orderByDesc("create_time");
        }*/

        IPage<Post> result = postMapper.selectPage(pageObj, wrapper);
        return Result.success(result);
    }

    @Override
    public Result searchPosts(String keyword, Integer page, Integer size) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return listPosts(page, size);
        }
        if (page == null || page < 1) page = 1;
        if (size == null || size < 1) size = 10;

        Page<Post> pageObj = new Page<>(page, size);
        QueryWrapper<Post> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1)
                .and(w -> w.like("title", keyword.trim())
                        .or()
                        .like("content", keyword.trim()))
                .orderByDesc("create_time");

        IPage<Post> result = postMapper.selectPage(pageObj, wrapper);
        return Result.success(result);
    }

    @Override
    public Result likePost(String userId, String id) {

        if (userId == null ||userId.trim().isEmpty()) {
            return Result.error("用户id不能为空");
        }
        if (id == null || id.trim().isEmpty()) {
            return Result.error("帖子ID不能为空");
        }



        QueryWrapper<Post> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id",id);
        Post post = postMapper.selectOne(queryWrapper);

        post.setLikeCount(post.getLikeCount()+1);


        return Result.success("点赞成功");


    }

}