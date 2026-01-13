package com.example.system.pojo.enrity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {
    private String message;
    private int code;
    private Object data;

    public Result success(Object data){
        Result result = new Result();
        result.code = 200;
        result.message="请求成功";
        result.data = data;
        return result;
    }

    public Result success(String mes){
        Result result = new Result();
        result.code = 200;
        result.message=mes;
        result.data = null;
        return result;
    }

    public Result error(String mes){
        Result result = new Result();
        result.code = 400;
        result.message=mes;
        return result;
    }
}
