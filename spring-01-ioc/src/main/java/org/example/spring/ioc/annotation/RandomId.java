package org.example.spring.ioc.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义注解：为Bean生成随机ID
 * 使用在类上，容器会为其生成一个随机的bean名称
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface RandomId {
    /**
     * ID前缀，默认为空
     */
    String prefix() default "";
}