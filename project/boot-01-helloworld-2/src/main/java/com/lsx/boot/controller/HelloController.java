package com.lsx.boot.controller;

import com.lsx.boot.bean.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author:lsx
 * @Date:2025/9/30
 * @Description:boot-01-helloworld-2
 */
@RestController
public class HelloController {
    @Autowired
    private Person person;

    @RequestMapping("/person")
    public Person person() {
        return person;
    }
}
