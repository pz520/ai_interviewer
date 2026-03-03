package com.interview.Service;


import com.interview.Mapper.LoginMapper;
import com.interview.pojo.LoginInfo;
import com.interview.pojo.User;

public interface LoginService {


    LoginInfo login(User user);

    LoginInfo register(User user);
}
