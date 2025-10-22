package com.lsx.boot.controller;

import com.lsx.boot.pojo.Person;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Date;

/**
 * @Author:lsx
 * @Date:2025/10/11
 * @Description:boot-05-web-01
 */
@Controller
public class ResponseTestController {

    /**
     * 1、浏览器发请求直接返回xml      [application/xml]       jacksonXmlConverter
     * 2、如果是ajax请求  返回json    [application/json]      jacksonJsonConverter
     * 3、如果硅谷app发请求，返回自定义协议数据   [application/x-guigu]  xxxxConverter
     *
     *
     * 步骤：
     * 1、添加自定义的MessageConverter进系统底层
     * 2、提醒底层就会统计出所有MessageConverter能操作哪些类型
     * 3、客户端内容协商 [guigu-->guigu]
     * @return
     */
    @ResponseBody
    @GetMapping("/test/person")
    public Person getPerson() {
        Person person = new Person();
        person.setAge(28);
        person.setBirth(new Date());
        person.setUserName("zhangsan");
        return person;
    }
}
