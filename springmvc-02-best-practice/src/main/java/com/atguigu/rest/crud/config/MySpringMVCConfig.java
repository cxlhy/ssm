package com.atguigu.rest.crud.config;

import com.atguigu.rest.crud.interceptor.MyHandleInterceptor0;
import com.atguigu.rest.crud.interceptor.MyHandleInterceptor1;
import com.atguigu.rest.crud.interceptor.MyHandleInterceptor2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class MySpringMVCConfig implements WebMvcConfigurer {


    @Autowired
    MyHandleInterceptor0 myHandleInterceptor0;
    @Autowired
    MyHandleInterceptor1 myHandleInterceptor1;
    @Autowired
    MyHandleInterceptor2 myHandleInterceptor2;


    @Override
    //所有的拦截器preHandle执行目标方法才执行，preHandle方法执行顺序是按照拦截器添加的顺序执行的,preHandle放回true，相应的afterCompletion执行
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(myHandleInterceptor0)
                .addPathPatterns("/**");//拦截所有请求
        registry.addInterceptor(myHandleInterceptor1)
                .addPathPatterns("/**");//拦截所有请求
        registry.addInterceptor(myHandleInterceptor2)
                .addPathPatterns("/**");//拦截所有请求

    }
}
