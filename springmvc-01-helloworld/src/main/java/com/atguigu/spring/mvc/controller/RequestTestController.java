package com.atguigu.spring.mvc.controller;

import com.atguigu.spring.mvc.bean.Person;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

@Slf4j
@RestController
public class RequestTestController {


    @RequestMapping("/handle01")
    public String handle01(
            String username,
            String password,
            String cellphone,
            boolean agreement) {
        System.out.println(username);
        System.out.println(password);
        System.out.println(cellphone);
        System.out.println(agreement);
        return "01ok";
    }

    //@RequestParam("username") 参数名要和前端传来的参数名一致，否则会报错，url一定要加上，不然会报错。
    //想要url上不带可以用defaultValue，也可以用required = false。
    @RequestMapping("/handle02")
    public String handle02(
            @RequestParam("username") String name,
            @RequestParam("password") String word,
            @RequestParam(value = "cellphone", defaultValue = "12345") String phone,
            @RequestParam(value = "agreement", required = false) boolean agree) {
        System.out.println(name);
        System.out.println(word);
        System.out.println(phone);
        System.out.println(agree);
        return "02ok";
    }

    @RequestMapping("/handle03")
    public String handle03(Person person) {
        System.out.println(person);
        return "03ok";
    }

    @RequestMapping("/handle04")
    public String handle04(@RequestHeader("host") String host,
                           @RequestHeader("connection") String connection) {
        System.out.println(host);
        System.out.println(connection);
        return "04ok" + host;
    }

    @RequestMapping("/handle05")
    public String handle05(@CookieValue("Idea-42eea63d") String haha) {
        System.out.println("cookie=" + haha);
        return "05ok" + haha;
    }

    @RequestMapping("/handle06")
    public String handle06(Person person) {
        System.out.println(person);
        return "06ok" + person;
    }

    @RequestMapping("/handle07")
    //1.@RequestBody 接收json数据2.把json数据转为java对象
    public String handle07(@RequestBody Person person) {
        System.out.println(person);
        return "07ok" + person;
    }

    /*@RequestMapping("/handle08")
    public String handle08(Person person,
                           @RequestParam(value = "headerImg", required = false) MultipartFile headerImgFile,
                           @RequestParam(value = "lifeImg", required = false) MultipartFile[] lifeImgFiles) throws IOException {

        // 处理头像

        String originalFilename = headerImgFile.getOriginalFilename();
        long size = headerImgFile.getSize();
        System.out.println("头像: " + originalFilename + ", 大小: " + size);
        InputStream inputStream = headerImgFile.getInputStream();
        System.out.println(originalFilename + " ==> " + size);
        headerImgFile.transferTo(new File("D:\\Photo\\" + originalFilename));
        System.out.println("头像=========================== ");

        // 处理生活照
        if (lifeImgFiles != null && lifeImgFiles.length > 0) {
            for (MultipartFile imgFile : lifeImgFiles) {
                imgFile.transferTo(new File("D:\\Photo\\" + imgFile.getOriginalFilename()));
            }
            System.out.println("生活照=========================== ");
        }


        return "08ok";
    }*/

    /**
     * 文件上传；
     * 1、@RequestParam 取出文件项，封装为MultipartFile，就可以拿到文件内容
     *
     * @param person
     * @return
     */
    @RequestMapping("/handle08")
    public String handle08(Person person,
                           @RequestParam("headerImg") MultipartFile headerImgFile,
                           @RequestPart("lifeImg") MultipartFile[] lifeImgFiles) throws IOException {

        //1、获取原始文件名
        String originalFilename = headerImgFile.getOriginalFilename();
        //2、文件大小
        long size = headerImgFile.getSize();
        //3、获取文件流
        InputStream inputStream = headerImgFile.getInputStream();
        System.out.println(originalFilename + " ==> " + size);
        //4、文件保存
        headerImgFile.transferTo(new File("D:\\img\\" + originalFilename));
        System.out.println("===============以上处理了头像=================");
        if (lifeImgFiles.length > 0) {
            for (MultipartFile imgFile : lifeImgFiles) {
                imgFile.transferTo(new File("D:\\img\\" + imgFile.getOriginalFilename()));
            }
            System.out.println("=======生活照保存结束==========");
        }
        System.out.println(person);
        return "ok!!!";
    }
}
