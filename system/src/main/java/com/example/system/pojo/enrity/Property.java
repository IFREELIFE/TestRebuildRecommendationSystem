package com.example.system.pojo.enrity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.system.constant.PropertyType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("property")
public class Property {
    @TableId(value = "id",type = IdType.AUTO)
    private float id;
    //房屋类型
    private PropertyType type;
    //卧室数量
    private int BedroomNum;
    //浴室数量
    private int BathroomNum;
    //最大入住人数
    private int maxGuest;
    //提供的设施
    private String amenities;
    //城市
    private String city;
    //街区号
    private String district;
    //单个卧室价格
    private float price;
    //创建时间
    private LocalDateTime createTime;
    //修改时间
    private LocalDateTime updateTime;
    public Boolean isEmpty() {
        return this.id == 0 && this.type == null && this.BedroomNum == 0 && this.BathroomNum == 0 &&
               this.maxGuest == 0 && (this.amenities == null || this.amenities.isEmpty()) &&
               (this.city == null || this.city.isEmpty()) && (this.district == null || this.district.isEmpty()) &&
               this.price == 0;
    }
}
