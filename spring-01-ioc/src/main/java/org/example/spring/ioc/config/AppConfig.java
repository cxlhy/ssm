package org.example.spring.ioc.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

// 导入其他配置类
@Import(PersonConfig.class)
@ComponentScan(basePackages = "org.example.spring.ioc")
@Configuration
public class AppConfig {
}
