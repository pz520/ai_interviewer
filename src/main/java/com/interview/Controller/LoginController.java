package com.interview.Controller;

import com.interview.Service.LoginService;
import com.interview.pojo.LoginInfo;
import com.interview.pojo.Result;
import com.interview.pojo.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;  // 改成完整的 import
import javax.servlet.http.HttpSession;        // 加上这个

@Slf4j
@RestController
@RequestMapping("/Login")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping
    public Result userLogin(@RequestBody User user, HttpServletRequest request) {
        // 1. 参数校验
        if (user == null || user.getPhone() == null || user.getPassword() == null) {
            return Result.error("账号密码不得为空！");
        }

        // 2. 调用service验证
        LoginInfo loginInfo = loginService.login(user);
        log.debug("查询得到loginInfo: {}", loginInfo);

        // 3. 如果登录成功，把用户信息存到Session
        if (loginInfo != null) {
            HttpSession session = request.getSession();
            session.setAttribute("userPhone", loginInfo.getPhone());
            session.setAttribute("userEmail", loginInfo.getEmail());
            session.setAttribute("userName", loginInfo.getUserName());

            // 设置session过期时间（120分钟）
            session.setMaxInactiveInterval(120 * 60);

            log.info("用户登录成功，userPhone: {}, 邮箱: {}",
                    loginInfo.getPhone(), loginInfo.getEmail());

            return Result.success(loginInfo);
        } else {
            return Result.error("用户名或密码错误");
        }
    }


    /**
     * 登出接口
     */
    @PostMapping("/logout")
    public Result logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();  // 销毁session
            log.info("用户已登出");
        }
        return Result.success("登出成功");
    }

    /**
     * 测试当前登录状态
     */
    @GetMapping("/checkLogin")
    public Result checkLogin(HttpSession session) {
        String userId = (String) session.getAttribute("userId");  // 改成 String
        if (userId != null) {
            return Result.success("已登录，用户ID: " + userId);
        } else {
            return Result.error("未登录");
        }
    }




    /**
     * 注册接口
     */
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        // 参数校验（Controller层只做简单校验）
        if (user.getPhone() == null || user.getPhone().length() != 11) {
            return Result.error("手机号格式错误");
        }
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            return Result.error("密码至少6位");
        }

        // 调用Service层处理业务
        LoginInfo registeredUser = loginService.register(user);

        if (registeredUser != null) {
            return Result.success(registeredUser);
        } else {
            return Result.error("注册失败");
        }
    }
}

/*package com.interview.Controller;


import com.interview.Service.LoginService;
import com.interview.pojo.LoginInfo;
import com.interview.pojo.Result;

import com.interview.pojo.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.server.servlet.Session;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpRequest;

@Slf4j
@RestController
@RequestMapping("/Login")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping
    public Result userLogin(@RequestBody User user,HttpServletRequest request){

        //参数校验
        if(user==null||user.getId()==null||user.getPassword()!=null){
            return Result.error("账号密码不得为空！");
        }

        LoginInfo  loginInfo = loginService.login(user);

        HttpSession httpSession = request.getSession();
        httpSession.setAttribute("usrId",loginInfo.getId());
        httpSession.setAttribute("usrName",loginInfo.getUserName());
        httpSession.setAttribute("usrEmail",loginInfo.getEmail());

        //设置过期时间
        httpSession.setMaxInactiveInterval(120 * 60); // 120分钟 //ToDo 不够再加

        return Result.success();
    }
}
*/