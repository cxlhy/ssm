package org.example.spring.ioc.controller;

import lombok.Data;
import org.example.spring.ioc.bean.Person;
import org.example.spring.ioc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;

@Data
@Controller
public class UserController {
    @Autowired
    UserService userService;
    @Autowired
    Person bill;
    @Autowired
    Person[] persons;
    @Autowired
    List<Person> personList;
    @Autowired
    Map<String,Person> map;
    @Autowired
    ApplicationContext applicationContext;
}
