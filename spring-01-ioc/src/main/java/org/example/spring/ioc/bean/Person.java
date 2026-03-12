package org.example.spring.ioc.bean;

import lombok.Data;
@Data
public class Person {
    public Person() {
        System.out.println("person constructor============================");
    }

    private String name;
    private int age;
    private String gender;
}
