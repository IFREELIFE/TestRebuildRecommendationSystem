package com.example.system.Controller;

import com.example.system.Service.UserService;
import com.example.system.pojo.VO.RegisterVo;
import com.example.system.pojo.enrity.Result;
import com.example.system.pojo.enrity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 用户模块
 */
@Component
@RestController("api/login")
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 登录接口
     * @param account
     * @param password
     * @return
     */
    @GetMapping("/login")
    public Result login(@RequestPart String account, @RequestPart String password){
        return userService.login(account,password);
    }

    /**
     * 创建账号接口
     * @param registerVo
     * @return
     */
    @PostMapping("/register")
    public Result register(@RequestBody RegisterVo registerVo){
        return userService.register(registerVo);
    }


    @GetMapping("/getUserInfo")
    public Result getUserInfo(@RequestParam float userId){
        return userService.getUserInfo(userId);
    }


    /**
     * 头像上传接口
     * @param image
     * @param username
     * @return
     */
    @PostMapping("/UploadAvatar")
    public Result UploadAvatar(@RequestParam("image") MultipartFile image,@RequestPart String username){
        return userService.UploadAvatar(image,username);
    }

    /**
     * 修改用户信息接口
     * @param user
     * @return
     */
    @PostMapping
    public Result UpdateUserInfo(@RequestBody User user){
        return userService.UpdateUserInfo(user);
    }
}
