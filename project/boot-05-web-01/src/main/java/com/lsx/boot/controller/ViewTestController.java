package com.lsx.boot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * @Author:lsx
 * @Date:2025/10/12
 * @Description:boot-05-web-01
 */

@Controller
public class ViewTestController {

    @GetMapping("/atguigu")
    public String atguigu(Model model) {
        model.addAttribute("msg", "你好 guigu");
        model.addAttribute("link", "https://www.baidu.com");
        return "success";
    }
}
