package com.lsx.boot;

import com.lsx.boot.bena.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author:lsx
 * @Date:2025/10/20
 * @Description:boot-09-features-profile
 */
@RestController
public class HelloController {

    @Value("${person.name:李四}")
    private String name;

    @Autowired
    private Person person;

    @GetMapping("/")
    public String hello() {
        return person.getClass().toString();
    }

    @GetMapping("/person")
    public Person person() {
        return person;
    }
}
