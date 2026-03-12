package org.example.spring.ioc.service;

import lombok.Data;
import org.example.spring.ioc.bean.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
@Data
@Service
public class UserService {
    @Qualifier("zhangsan")
    @Autowired
    Person aut;
}
