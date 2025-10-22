package com.lsx.hello.service;

import com.lsx.hello.bean.HelloProperties;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Author:lsx
 * @Date:2025/10/20
 * @Description:boot-09-customer-starter
 * 默认不要放在容器中
 */

public class HelloService {
    @Autowired
    HelloProperties helloProperties;
    public String sayHello(String userName) {
        return helloProperties.getPrefix() + ":" + userName + ">" + helloProperties.getSuffix();
    }
}
