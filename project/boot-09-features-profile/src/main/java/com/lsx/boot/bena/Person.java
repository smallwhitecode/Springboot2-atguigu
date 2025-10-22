package com.lsx.boot.bena;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Author:lsx
 * @Date:2025/10/20
 * @Description:boot-09-features-profile
 */

public interface Person {
    String getName();
    Integer getAge();

}
