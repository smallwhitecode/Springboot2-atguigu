package com.lsx.admin.actuator.info;

import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

/**
 * @Author:lsx
 * @Date:2025/10/19
 * @Description:boot-05-web-admin
 */
@Component
public class AppInfoContributor implements InfoContributor {
    @Override
    public void contribute(Info.Builder builder) {
        builder.withDetail("appName","boot-admin")
                .withDetail("aaaa","aaaaa")
                .withDetail("bbb",1111)
                .withDetail("tag",true);
    }
}
