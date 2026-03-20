package com.atguigu.rest.crud.bean;


import lombok.Data;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
//@Component
@Data
public class Employee {
    private Long id;
    private String name;
    private Integer age;
    private String email;
    private String gender;
    private String address;
    private BigDecimal salary;
}
