package com.lsx.boot.controller;

import com.lsx.boot.pojo.Person;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// @RestController里面自带了 @ResponseBody，表示返回的数据为值：返回的字符串为值，
// @Controller单纯表示控制器，配合forward可以实现页面跳转，配合thymeleaf可以实现静态页面跳转
@RestController
public class ParameterTestController {

    @PostMapping("/saveuser")
    public Person saveUser(Person person){
        return person;
    }

    @GetMapping("/car/{id}/owner/{username}")
    public Map<String, Object> getCar(@PathVariable("id") Integer id,
                                      @PathVariable("username") String name,
                                      @PathVariable Map<String, String> pv, // 将所有路径变量名和值填充映射
                                      @RequestHeader("User-Agent") String userAgent,
                                      @RequestHeader Map<String, String> header,
                                      @RequestParam("age") Integer age,
                                      @RequestParam("inters")List<String> inters,
                                      @RequestParam Map<String ,String> params,
                                      @CookieValue("Idea-3e9a3655") String cookie_value,
                                      @CookieValue("Idea-3e9a3655") Cookie cookie,
                                      @RequestBody String cotent){
        Map<String, Object> map = new HashMap<>();

//        map.put("id",id);
//        map.put("name", name);
//        map.put("pv", pv);
//        map.put("userAgent",userAgent);
//        map.put("headers",header);
        map.put("age", age);
        map.put("inters", inters);
        map.put("params", params);
        String name1 = cookie.getName();
        if (name1 != null){
            System.out.println(cookie.getValue());
        }
        map.put("cookie", cookie.toString());

        return map;
    }

    @PostMapping("/save")
    public Map<String, String> postMethod(@RequestBody String content){
        Map<String, String> map = new HashMap<>();
        map.put("content", content);
        return map;
    }
}
