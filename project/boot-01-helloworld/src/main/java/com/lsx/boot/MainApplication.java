package com.lsx.boot;

import com.lsx.boot.bean.Pet;
import com.lsx.boot.bean.User;
import com.lsx.boot.config.MyConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * @Author:lsx
 * @Date:2025/9/29
 * @Description:boot-01-helloworld
 *
 * 主程序类
 * @SpringBootApplication：这是一个SpringBoot应用
 */

@SpringBootApplication
public class MainApplication {

    public static void main(String[] args) {
        // 1、放回我们的IOC容器
        ConfigurableApplicationContext run = SpringApplication.run(MainApplication.class, args);

        // 2、查看容器里面的组件
        String[] names = run.getBeanDefinitionNames();
        for (String name : names) {
            System.out.println(name);
        }

        Pet tom01 = run.getBean("tom", Pet.class);
        Pet tom02 = run.getBean("tom", Pet.class);

        System.out.println(tom01 == tom02);

        MyConfig bean = run.getBean(MyConfig.class);
        User user = bean.user01();
        User user1 = bean.user01();
        System.out.println(user == user1);
    }
}
