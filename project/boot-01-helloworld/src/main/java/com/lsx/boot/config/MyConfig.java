package com.lsx.boot.config;

import com.lsx.boot.bean.Car;
import com.lsx.boot.bean.Pet;
import com.lsx.boot.bean.User;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

/**
 * @Author:lsx
 * @Date:2025/9/29
 * @Description:boot-01-helloworld
 */
@Configuration(proxyBeanMethods = true)
@EnableConfigurationProperties(Car.class)
public class MyConfig {

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public User user01() {
        User zhangsan = new User("zhangsan", 18);
        zhangsan.setPet(tomcat());
        return zhangsan;
    }

    @Bean("tom")
    @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
    public Pet tomcat() {
        return new Pet("tomcat");
    }
}
