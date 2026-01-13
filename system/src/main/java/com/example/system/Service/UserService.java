package com.example.system.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.system.pojo.VO.RegisterVo;
import com.example.system.pojo.enrity.Result;
import com.example.system.pojo.enrity.User;
import org.springframework.web.multipart.MultipartFile;

public interface UserService extends IService<User> {

    Result login(String accpunt,String password);

    Result register(RegisterVo registerVO);

    Result UploadAvatar(MultipartFile image, String username);

    Result UpdateUserInfo(User user);

    Result getUserInfo(float userId);
}
