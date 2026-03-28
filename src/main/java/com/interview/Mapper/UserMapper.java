package com.interview.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interview.pojo.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
