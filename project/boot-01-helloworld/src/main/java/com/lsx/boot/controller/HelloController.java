package com.lsx.boot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author:lsx
 * @Date:2025/9/29
 * @Description:boot-01-helloworld
 */
//@Controller
//@ResponseBody
@RestController
public class HelloController {

    @RequestMapping("/hello")
    public String hello() {
        return "hello,Spring Boot 2!";
    }
}
