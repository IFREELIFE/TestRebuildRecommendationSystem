package com.example.system.Controller;

import com.example.system.Service.PropertyService;
import com.example.system.pojo.enrity.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/api/property")
public class PropertyController {
    @Autowired
    private PropertyService service;

    /**
     * 获取所有物业信息（直接获取）
     * @return
     */
    @GetMapping("/all")
    public Result getAllProperties() {
        return service.getAllProperties();
    }


    /**
     * 分页查询所有房源信息
     * @return
     */
    @GetMapping("/page")
    public Result getAllPropertiesPage() {
        return  service.getAllPropertiesPage();
    }

    /**
     * 根据id查询
     * @param name
     * @return
     */
    @GetMapping("/getById")
    public Result getPropertyById(@RequestParam String name ) {
        return service.getByName(name);
    }


    @PostMapping("/add")
    public Result addProperty() {
        return new Result().success("添加物业信息成功");
    }

}
