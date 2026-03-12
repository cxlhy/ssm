package org.example.spring.ioc;

import lombok.extern.slf4j.Slf4j;
import org.example.spring.ioc.bean.Cat;
import org.example.spring.ioc.bean.User;
import org.example.spring.ioc.service.HahaService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/*
 * 这个是主入口类，称为主程序类
 * */

/*这是一个 Lombok 的 `@Slf4j` 注解。

**详细解释如下：**

1.  **来源**：它来自 Project Lombok 项目，这是一个可以帮助 Java 开发者减少样板代码的库。
2.  **作用**：`@Slf4j` 是一个便利注解（Annotation）。当你在一个类上使用它时，Lombok 会在编译阶段自动为这个类生成一个日志记录器（Logger）实例。
3.  **生成的代码**：它具体生成的代码等效于下面这一行：
    ```java
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(Spring01IocApplication.class);
    ```
4.  **好处**：使用这个注解后，你就不需要手动编写上面那行创建 Logger 实例的代码了。你可以直接在类的任何方法中使用 `log` 变量来记录日志，例如：
    *   `log.info("应用程序启动成功");`
    *   `log.debug("调试信息: {}", someVariable);`
    *   `log.error("发生错误", exception);`

**总结来说，`@Slf4j` 的作用就是自动为你创建一个名为 `log` 的 SLF4J 日志对象，从而简化日志代码的编写。***/
@Slf4j
@SpringBootApplication
public class Spring01IocApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println("============================================");
        User bean = ioc.getBean(User.class);
        System.out.println(bean);
    }
    /*public static void test08(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        Cat bean = ioc.getBean(Cat.class);
        System.out.println(bean);

    }
    public static void test07(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Spring01IocApplication.class, args);
        HahaService bean = run.getBean(HahaService.class);
        String osType = bean.getOsType();
        System.out.println(osType);
        String myName = bean.getMyName();
        System.out.println(myName);
    }
    public static void test06(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Spring01IocApplication.class, args);
        UserService bean = run.getBean(UserService.class);
        System.out.println(bean);
    }

    public static void test05(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        Map<String, UserController> beansOfType = ioc.getBeansOfType(UserController.class);
        System.out.println(beansOfType);
    }
    public static void test04(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        Map<String, Person> beansOfType = ioc.getBeansOfType(Person.class);
        Dog bean = ioc.getBean(Dog.class);
        System.out.println(bean);
        System.out.println(beansOfType);
    }
    public static void test03(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println("ioc =======================" + ioc);
        Person zhangsan1 = ioc.getBean("zhangsan", Person.class);
        zhangsan1.setName("zhangsan1");
        System.out.println(zhangsan1);
        Person zhangsan2 = ioc.getBean("zhangsan", Person.class);
        zhangsan2.setName("zhangsan2");
        System.out.println(zhangsan2);
        System.out.println(zhangsan1 == zhangsan2);
        System.out.println("======================================");
        Dog bean = ioc.getBean(Dog.class);
        System.out.println(bean);
        System.out.println("======================================");
        Car bean1 = ioc.getBean(Car.class);
        Car bean2 = ioc.getBean(Car.class);
        System.out.println(bean1 == bean2);
        Map<String, Car> beansOfType = ioc.getBeansOfType(Car.class);
        System.out.println(beansOfType);


    }


    public static void test02(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println("ioc =" + ioc);
        System.out.println(ioc.getBean(UserDao.class));
    }


    public static void test(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println("ioc =" + ioc);
        System.out.println("===============================");
        *//*String[] beanNames = ioc.getBeanDefinitionNames();
        for (String name : beanNames) {
            System.out.println("name ="+name);
        }*//*
     *//*Person person = (Person) ioc.getBean("person");//ioc.getBean("person",Person.class)
        System.out.println(person);*//*
        Map<String, Person> person1 = ioc.getBeansOfType(Person.class);
        System.out.println(person1);

    }*/


}
