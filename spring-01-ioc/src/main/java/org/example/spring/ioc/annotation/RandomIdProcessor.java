package org.example.spring.ioc.annotation;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * 处理 @RandomId 注解的后置处理器
 * 为标注了 @RandomId 的Bean生成随机ID
 */
@Component
public class RandomIdProcessor implements BeanPostProcessor {

    private final Map<String, String> randomIdMap = new HashMap<>();
    private final Random random = new Random();

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        // 检查Bean是否标注了 @RandomId 注解
        RandomId randomId = bean.getClass().getAnnotation(RandomId.class);
        if (randomId != null) {
            // 生成随机ID
            String prefix = randomId.prefix();
            String id = prefix + random.nextInt(10000);
            randomIdMap.put(beanName, id);
            System.out.println("为Bean [" + beanName + "] 生成随机ID: " + id);
        }
        return   bean;
    }

    /**
     * 获取Bean的随机ID
     */
    public String getRandomId(String beanName) {
        return randomIdMap.get(beanName);
    }
}