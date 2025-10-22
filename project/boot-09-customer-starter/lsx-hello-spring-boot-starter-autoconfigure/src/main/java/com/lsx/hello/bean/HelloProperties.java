package com.lsx.hello.bean;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @Author:lsx
 * @Date:2025/10/20
 * @Description:boot-09-customer-starter
 */

@ConfigurationProperties("lsx.hello")
public class HelloProperties {
    private String prefix;
    private String suffix;

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }
}
