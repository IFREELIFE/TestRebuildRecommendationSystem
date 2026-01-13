package com.example.system.Service.ServiceImpl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.system.Mapper.UserMapper;
import com.example.system.Service.UserService;
import com.example.system.pojo.VO.RegisterVo;
import com.example.system.pojo.enrity.Result;
import com.example.system.pojo.enrity.User;
import com.example.system.tool.JwtUtil;
import com.example.system.tool.MDutil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import static com.example.system.constant.SystemContant.USER_LOGIN_STATE;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper,User> implements UserService {

    @Autowired
    private UserMapper userMapper;

    private final String uploadDir = USER_LOGIN_STATE;
    @Autowired
    private UserService userService;

    @Override
    public Result login(String account,String password) {
        String s = MDutil.calculateMD5(password);
        QueryWrapper<User> like = new QueryWrapper<User>()
                .eq("account",account)
                .eq("password",s);
        User user = userMapper.selectOne(like);
        if(!user.isEmpty()){
            JwtUtil.generateToken(user.getPassword(),user.getId());

            return new Result().success("登录成功，欢迎");
        }
        return new Result().error("账号或者密码出错");
    }


    @Override
    public Result register(RegisterVo registerVO) {
        User user = new User();
        BeanUtils.copyProperties(registerVO,user);
        user.setPassword(MDutil.calculateMD5(user.getPassword()));
        int insert = userMapper.insert(user);
        if (insert > 0){
            return new Result().success("创建成功");
        }
        return new Result().error("创建失败，请再次尝试");
    }

    @Override
    public Result UploadAvatar(MultipartFile image, String username) {
        if (image == null || image.isEmpty() || image.getSize() <= 0) {
            return new Result().error("文件为空或大小为0");
        }
        String name = image.getOriginalFilename();
        // 防御性校验：避免原始文件名为 null
        if (name == null || name.trim().isEmpty()) {
            return new Result().error("无法获取有效文件名");
        }
        String uuid = UUID.randomUUID().toString();
        String extname = "";
        int index = name.lastIndexOf(".");
        if (index != -1 && index < name.length() - 1) {
            // 截取后缀（包含 .），避免最后一个字符是 . 的情况（如 "avatar."）
            extname = name.substring(index);
        }else {
            return new Result().error("用户提供的文件格式不对");
        }
        String endname = uuid+extname;
        Path filePath = Paths.get(uploadDir, endname);
        if (!Files.exists(filePath.getParent())) {
            try {
                Files.createDirectories(filePath);
                image.transferTo(filePath.toFile());
                QueryWrapper<User> account = new QueryWrapper<User>()
                        .eq("account", username);
                if (this.count(account)>0){
                    User one = userService.getOne(account);
                    one.setEmail(filePath.toString());
                    userMapper.updateById(one);
                    return new Result().success("文件上传成功");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return new Result().error("文件上传失败，请重试");
    }

    @Override
    public Result UpdateUserInfo(User user) {
        if(user.isEmpty()){
            return new Result().error("用户信息不能为空");
        }
        QueryWrapper<User> account = new QueryWrapper<User>().eq("account", user.getAccount());
        int i = userMapper.update(user, account);
        if (i > 0){
            return new Result().success("用户信息更新成功");
        }
        return new Result().error("用户信息更新失败，请重试");
    }

    @Override
    public Result getUserInfo(float userId) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<User>()
                .eq("id", userId);
        User user = userMapper.selectOne(queryWrapper);
        if (user != null && !user.isEmpty()) {
            return new Result().success(user);
        }
        return new Result().error("未找到对应用户信息");
    }

}
