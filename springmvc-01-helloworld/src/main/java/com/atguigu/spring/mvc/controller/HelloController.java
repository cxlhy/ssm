package com.atguigu.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@RestController//@ResponseBody// 响应体注解,作用：将返回值作为HTTP响应正文返回给客户端+@Controller

public class HelloController {

    /*精确路径全局唯一
    * 路径位置通配符：多个匹配则精确优先
    * ? 匹配一个字符
    * * 匹配多个字符
    * ** 匹配多层路径，不限层数
    *精确程度：完全匹配> ? > * > **
    * ?和*都可以写中间
    * **只能写到最后
    *
    * */

    @RequestMapping("/hello")// 请求映射,作用：指定请求的URL地址
    public String hello() {
        System.out.println("hello");
        return "Hello Spring MVC!";// 返回视图名称
        // 实际开发中，此处通常返回一个页面路径
    }
    @ResponseBody// 响应体注解,作用：将返回值作为HTTP响应正文返回给客户端
    @RequestMapping("/hell?")// 请求映射,作用：指定请求的URL地址
    public String hello01() {
        System.out.println("hello01");
        return "Hello01!";// 返回视图名称
        // 实际开发中，此处通常返回一个页面路径
    }
    @RequestMapping("/he*ll")// 请求映射,作用：指定请求的URL地址
    public String hello02() {
        System.out.println("hello02");
        return "Hello02!";// 返回视图名称
        // 实际开发中，此处通常返回一个页面路径
    }
    @RequestMapping("/hello/**")// 请求映射,作用：指定请求的URL地址
    public String hello03() {
        System.out.println("hello03");
        return "Hello03!";// 返回视图名称
        // 实际开发中，此处通常返回一个页面路径
    }
    @RequestMapping("/he/**llo")// 请求映射,作用：指定请求的URL地址
    public String hello04() {
        System.out.println("hello03");
        return "Hello03!";// 返回视图名称
        // 实际开发中，此处通常返回一个页面路径
    }
}
