package com.atguigu.rest.crud.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import org.springframework.stereotype.Component;

import java.io.IOException;

//@WebFilter(urlPatterns = "/hello"),原生web注解没有用了
@Component//拦截所有请求
public class HelloFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("filter前置。。。执行了");
        filterChain.doFilter(servletRequest, servletResponse);
        System.out.println("filter后置。。。执行了");
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
