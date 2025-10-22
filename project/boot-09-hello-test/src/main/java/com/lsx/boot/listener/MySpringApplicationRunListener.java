package com.lsx.boot.listener;

import org.springframework.boot.ConfigurableBootstrapContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringApplicationRunListener;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

import java.time.Duration;

/**
 * @Author:lsx
 * @Date:2025/10/20
 * @Description:boot-09-hello-test
 */

public class MySpringApplicationRunListener implements SpringApplicationRunListener {

    private SpringApplication springApplication;

    //需要一个有参构造器，且必须是这两个参数
    public MySpringApplicationRunListener(SpringApplication application, String[] args) {
        this.springApplication=application;
        System.out.println("MySpringApplicationRunListener  ...instance...");
    }

    @Override
    public void starting(ConfigurableBootstrapContext bootstrapContext) {
        System.out.println("MySpringApplicationRunListener  ... starting ..." );
    }

    @Override
    public void environmentPrepared(ConfigurableBootstrapContext bootstrapContext, ConfigurableEnvironment environment) {
        System.out.println("MySpringApplicationRunListener  ... environmentPrepared ..." );
    }

    @Override
    public void contextPrepared(ConfigurableApplicationContext context) {
        System.out.println("MySpringApplicationRunListener  ... contextPrepared ..." );
    }

    @Override
    public void contextLoaded(ConfigurableApplicationContext context) {
        System.out.println("MySpringApplicationRunListener  ... contextLoaded ..." );
    }

    @Override
    public void started(ConfigurableApplicationContext context) {
        System.out.println("MySpringApplicationRunListener  ... started ..." );
    }

    @Override
    public void running(ConfigurableApplicationContext context) {
        System.out.println("MySpringApplicationRunListener  ... running ..." );
    }

    @Override
    public void failed(ConfigurableApplicationContext context, Throwable exception) {
        System.out.println("MySpringApplicationRunListener  ... failed ..." );
    }
}
