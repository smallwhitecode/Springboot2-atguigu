package com.lsx.admin.actuator.health;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.actuate.health.AbstractHealthIndicator;
import org.springframework.boot.actuate.health.Health;
import org.springframework.stereotype.Component;

import java.io.File;

/**
 * @Author:lsx
 * @Date:2025/10/19
 * @Description:boot-05-web-admin
 */
@Slf4j
@Component
//类的后缀名  必须为HealthIndicator
public class MyComponentHealthIndicator extends AbstractHealthIndicator {
    /**
     * 真实的检查方法
     * @param builder 不可变 Health 实例的生成器
     * @throws Exception 异常
     */
    @Override
    protected void doHealthCheck(Health.Builder builder) throws Exception {
        //比如测试数据库的连接，文件存不存在等等
        if (new File("E:\\java学习\\springboot\\SpringBoot2\\SpringBoot2核心技术.md").exists()) {
            log.info("E:\\java学习\\springboot\\SpringBoot2\\SpringBoot2核心技术.md   文件存在");
            builder.up();
        } else {
            log.info("E:\\java学习\\springboot\\SpringBoot2\\SpringBoot2核心技术.md   文件不存在");
            builder.down();
        }
        builder.withDetail("fileName","SpringBoot2核心技术.md")
                .withDetail("path","E:\\java学习\\springboot\\SpringBoot2\\SpringBoot2核心技术.md")
                .withDetail("directory","E:\\java学习\\springboot\\SpringBoot2");
    }
}
