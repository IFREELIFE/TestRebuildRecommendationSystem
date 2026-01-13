package com.example.system.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.system.pojo.VO.RegisterVo;
import com.example.system.pojo.enrity.Property;
import com.example.system.pojo.enrity.Result;
import com.example.system.pojo.enrity.User;
import org.springframework.web.multipart.MultipartFile;

public interface PropertyService extends IService<Property> {

    Result getAllProperties();

    Result getAllPropertiesPage();

    Result getByName(String name);
}
