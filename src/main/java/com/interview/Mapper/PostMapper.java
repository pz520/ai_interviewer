package com.interview.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interview.pojo.Post;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PostMapper extends BaseMapper<Post> {

}
