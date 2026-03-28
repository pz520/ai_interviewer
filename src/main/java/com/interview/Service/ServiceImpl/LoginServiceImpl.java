package com.interview.Service.ServiceImpl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.interview.Mapper.LoginMapper;
import com.interview.Service.LoginService;
import com.interview.pojo.LoginInfo;
import com.interview.pojo.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginMapper loginMapper;

    @Override
    public LoginInfo login(User user) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("id",user.getId());
        User userSelect = loginMapper.selectOne(wrapper);
        System.out.println("检验是否得到UsertSelect:"+userSelect);
        if(userSelect==null){
            return null;
        }else{
            return new LoginInfo(userSelect.getId(), userSelect.getUserName(), userSelect.getEmail());
        }
    }

    @Override
    public LoginInfo register(User user) {
        // 1. 检查手机号是否已注册（业务逻辑放Service）
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("id", user.getId());
        if (loginMapper.selectCount(wrapper) > 0) {
            return null;  // 手机号已注册，返回null
        }

        // 2. 补全用户信息

        // 3. 插入数据库

        loginMapper.insert(user);
        log.debug("{}",user);
        return new LoginInfo(user.getId(), user.getUserName(), user.getEmail());
    }



}
