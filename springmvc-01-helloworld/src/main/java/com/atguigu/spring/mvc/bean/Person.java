package com.atguigu.spring.mvc.bean;

import lombok.Data;

@Data
public class Person {
    private String username;
    private String password;
    private String cellphone;
    private boolean agreement;
    private Address address;
    private String sex;
    private String[] hobby;
    private String grade;

    @Data
    public static class Address {
        private String province;
        private String city;
        private String area;
    }
}
