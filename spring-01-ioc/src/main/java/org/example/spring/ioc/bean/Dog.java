package org.example.spring.ioc.bean;

import lombok.Data;

@Data
public class Dog {
    public Dog() {

        System.out.println("Dog ----------------无参构造方法执行");
    }
}
