package org.example.spring.ioc.config;

import org.example.spring.ioc.bean.Dog;
import org.example.spring.ioc.service.UserService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DogConfig {
    //@Lazy
    //@Lazy作用：懒加载，只有在第一次使用的时候才会创建对象
    //@ConditionalOnMissingBean(value = {UserService.class}) //只有在容器中没有这个bean的时候才会创建
    //@ConditionalOnBean //只有在容器中有这个bean的时候才会创建
    //@ConditionalOnResource(resources = "classpath:condition/MacCondition.txt") //只有在资源文件存在的时候才会创建
    @Bean
    public Dog dog(){
        return new Dog();
    }
}
