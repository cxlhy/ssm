package org.example.spring.ioc.service;

import lombok.Getter;
import lombok.ToString;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
@Getter
@ToString
@Service
public class HahaService implements EnvironmentAware, BeanNameAware {
    private Environment environment;
    private String myName;
    @Override
    public void setBeanName(String name) {
        this.myName = name;
    }
    public String getOsType() {
        return environment.getProperty("os.name");
    }
    @Override
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }
}
