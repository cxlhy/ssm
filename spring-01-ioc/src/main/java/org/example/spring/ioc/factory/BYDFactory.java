package org.example.spring.ioc.factory;

import org.example.spring.ioc.bean.Car;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.stereotype.Component;
//注意这个实例对象在被访问时才会被创建出来！！而不是容器创建完毕前！
@Component
// 注意这里的泛型要和getObject()方法返回的类型一致
//组件类型是Car(泛型指定的类型)，但是工厂类型是BYDFactory，组件名是工厂名
public class BYDFactory implements FactoryBean<Car> {
    @Override
    public  Car getObject() throws Exception {
        //延迟加载，只有在访问时才会创建对象
        Car car = new Car();
        return car;
    }

    @Override
    // 返回组件的类型
    public  Class<?> getObjectType() {
        return Car.class;
    }

    @Override
    // 单例模式
    public boolean isSingleton() {
        return true;
    }
}
