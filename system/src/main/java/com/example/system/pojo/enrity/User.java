package com.example.system.pojo.enrity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("User")
public class User {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    //账号
    private String account;
    //密码
    private String password;
    //昵称
    private String nickname;
    //头像
    private String avatar;
    //手机号
    private String phone;
    //邮箱
    private String email;
    //订单数量
    private int orderNumber;
    //创建时间
    private LocalDateTime createTime;
    //修改时间
    private LocalDateTime updateTime;
    public Boolean isEmpty() {
        return this.id == 0 && (this.account == null || this.account.isEmpty()) &&
               (this.password == null || this.password.isEmpty()) &&
               (this.avatar == null || this.avatar.isEmpty()) &&
               (this.phone == null || this.phone.isEmpty()) &&
               (this.email == null || this.email.isEmpty()) &&
               this.orderNumber == 0;
    }
}
