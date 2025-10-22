package com.lsx.boot.listener;

import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;

/**
 * @Author:lsx
 * @Date:2025/10/20
 * @Description:boot-09-hello-test
 */

public class MyApplicationListener implements ApplicationListener {
    @Override
    public void onApplicationEvent(ApplicationEvent event) {
        System.out.println("MyApplicationListener ...onApplicationEvent..");
        System.out.println(event.getClass());
    }
}
