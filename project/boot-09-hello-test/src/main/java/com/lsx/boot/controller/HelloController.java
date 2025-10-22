package com.lsx.boot.controller;

import com.lsx.hello.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author:lsx
 * @Date:2025/10/20
 * @Description:boot-09-hello-test
 */

@RestController
public class HelloController {

    @Autowired
    HelloService helloService;

    @GetMapping("/hello")
    public String sayHello(String name) {
        String s = helloService.sayHello("张三");
        return s;
    }
}
