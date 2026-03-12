package org.example.spring.ioc.bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

@Slf4j//作用：打印日志
@Data
public class User implements InitializingBean, DisposableBean {
    private String username;
    private String password;
    private Car car;
    @Autowired
    public void setCar(Car car){
        System.out.println("User ==>自动注入-------");
        this.car=car;
    }
    public User(){
        System.out.println("User ==>User构造器");
    }
    @PostConstruct
    public void postConstruct(){
        System.out.println("User ==>postConstruct");
    }
    @PreDestroy
    public void preDestroy(){
        System.out.println("User ==>preDestroy");

    }
    public void initUser() {
        System.out.println("User ==>initUser");
    }
    public void destroyUser(){
        System.out.println("User ==>destroyUser");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("User ==>[DisposableBean]destroy");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
    System.out.println("User ==>[InitializingBean]afterPropertiesSet");
    }
}
