package org.example.spring.ioc.config;

import org.example.spring.ioc.bean.Person;
import org.example.spring.ioc.condition.MacCondition;
import org.example.spring.ioc.condition.WindowsCondition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration//配置类
public class PersonConfig {
    //@Conditional既可以放在配置类上，也可以放在方法上
    @Conditional(MacCondition.class)
    @Bean("joe")//通过方法名作为bean的id,()可以改
    public Person joe(){
        Person person = new Person();
        person.setName("乔布斯");
        person.setAge(20);
        person.setGender("男");
        return person;
    }
    @Conditional(WindowsCondition.class)
    @Bean("bill")//通过方法名作为bean的id,()可以改
    public Person bill(){
        Person person = new Person();
        person.setName("比尔盖茨");
        person.setAge(20);
        person.setGender("男");
        return person;
    }

    @Scope ("prototype")//设置作用域为原型模式，每次调用都会创建一个新的实例
    //@Scope("singleton")//设置作用域为单例模式，只有一个实例
    //两个zhangsan以最先配置为准
    //@Primary//让同名bean优先使用该方法创建的实例
    @Bean("zhangsan")//通过方法名作为bean的id,()可以改
    public Person zhangsan(){

        Person person = new Person();
        person.setName("zhangsan");
        person.setAge(20);
        person.setGender("男");
        return person;
    }
    /*@Bean("zhangsan")//通过方法名作为bean的id,()可以改
    public Person haha(){
        Person person = new Person();
        person.setName("zhangsan");
        person.setAge(20);
        person.setGender("男");
        return person;
    }*/
    @Bean("lisi")//通过方法名作为bean的id,()可以改
    public Person lisi(){
        Person person = new Person();
        person.setName("lisi");
        person.setAge(20);
        person.setGender("男");
        return person;
    }
}
