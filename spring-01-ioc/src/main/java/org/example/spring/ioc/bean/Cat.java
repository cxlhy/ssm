package org.example.spring.ioc.bean;


import lombok.Data;
import org.example.spring.ioc.annotation.RandomId;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;

@Data
//说明属性来源文件
@PropertySource("classpath:cat.properties")
@Component
@RandomId(prefix = "cat_")
public class Cat {
    @Value("${Cat.name:Tom}")
    private String name;
    @Value("${Cat.color:black}")
    private String color;
    @Value("${Cat.size:small}")
    private String size;
    @Value("${Cat.age:1}")
    private int age;
    public Cat() {
    }

}
