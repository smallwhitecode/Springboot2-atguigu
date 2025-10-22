package com.lsx.boot;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author:lsx
 * @Date:2025/9/29
 * @Description:boot-01-helloworld
 */
@RestController
public class WorldController {

    @RequestMapping("/w")
    public String world() {
        return "world";
    }
}
