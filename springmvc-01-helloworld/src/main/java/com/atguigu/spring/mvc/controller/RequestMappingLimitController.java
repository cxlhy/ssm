package com.atguigu.spring.mvc.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RequestMappingLimitController {

    /*
    * 请求方式：GET,POST,PUT,DELETE,PATCH,HEAD,OPTIONS
    *
    *
    * */
    @RequestMapping(value = "/test01",method = {RequestMethod.DELETE,RequestMethod.GET})
    public String test01(){
        return "hello world";
    }
    //限制请求参数
    @RequestMapping(value = "/test02",params = {"username=10","password"})
    public String test02(){
        return "hello world02";
    }
    //限制请求头
    @RequestMapping(value = "/test03",headers = {"haha"})
    public String test03(){
        return "hello world03";
    }
    //限定媒体类型
    @RequestMapping(value = "/test04",consumes = {"application/json"})
    public String test04(){
        return "hello world04";
    }

    //响应内容类型
    @RequestMapping(value = "/test06",produces = {"text/html"})
    public String test05(){
        return "<h3>hello world05</h3>";
    }
}
