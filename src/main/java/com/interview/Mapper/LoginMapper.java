package com.interview.Mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interview.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LoginMapper extends BaseMapper<User> {

    @Select("SELECT phone, user_name, password, email from user where phone=#{phone}")
     public User selectUser(User user);

}
