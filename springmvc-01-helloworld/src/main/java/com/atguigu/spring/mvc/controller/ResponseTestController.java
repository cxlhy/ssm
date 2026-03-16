package com.atguigu.spring.mvc.controller;

import com.atguigu.spring.mvc.bean.Person;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLEncoder;

@RestController
@Slf4j
public class ResponseTestController {


    @RequestMapping("/resp01")
    public Person resp01(){
        Person person = new Person();
        person.setUsername("zhangsan");
        person.setPassword("123456");
        person.setCellphone("123456789");
        person.setAgreement(true);
        person.setSex("male");
        person.setHobby(new String[]{"football","basketball"});
        return person;
    }
    @RequestMapping("/download")
    public ResponseEntity<InputStreamResource> download() throws IOException {

        FileInputStream inputStream = new FileInputStream("D:\\img\\logo.png");
        //一口气读取文件内容，可能溢出内存
        //byte[] bytes = inputStream.readAllBytes();
        //文件名中文乱码问题
        String encode = URLEncoder.encode("哈哈.png", "UTF-8");
        //解决文件溢出，不能重复读取
        InputStreamResource resource = new InputStreamResource(inputStream);

        return ResponseEntity.ok()//状态码，200
                //内容类型
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                //内容长度
                .contentLength(inputStream.available())
                //内容处理方式Content-Disposition
                .header("Content-Disposition", "attachment; filename="+encode)//文件名
                .body(resource);

    }
}
