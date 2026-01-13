package com.example.system.Service.ServiceImpl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.example.system.Mapper.PropertyMapper;
import com.example.system.Service.PropertyService;
import com.example.system.pojo.enrity.Property;
import com.example.system.pojo.enrity.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyServiceImpl extends ServiceImpl<PropertyMapper, Property> implements PropertyService {
    @Autowired
    private PropertyMapper propertyMapper;

    @Override
    public Result getAllProperties() {
        List<Property> list = list();
        return new Result().success(list);
    }

    @Override
    public Result getAllPropertiesPage() {
        Page<Property> page = new Page<>(1, 5);
        IPage<Property> PropertiesPage = page(page);
        return new Result().success(PropertiesPage);
    }

    @Override
    public Result getByName(String name) {
        QueryWrapper<Property> queryWrapper = new QueryWrapper<Property>()
                .eq("name", name);
        Property property = propertyMapper.selectOne(queryWrapper);
        if (property == null|| property.isEmpty()) {
            return new Result().error("未找到对应房屋信息");
        }
        return new Result().success(property);
    }
}
