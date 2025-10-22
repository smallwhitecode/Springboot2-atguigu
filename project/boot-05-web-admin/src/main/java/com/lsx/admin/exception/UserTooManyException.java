package com.lsx.admin.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * @Author:lsx
 * @Date:2025/10/15
 * @Description:boot-05-web-admin
 */
@ResponseStatus(value = HttpStatus.FORBIDDEN,reason = "用户数量太多")
public class UserTooManyException extends RuntimeException {

    public UserTooManyException() {

    }

    public UserTooManyException(String message) {
        super(message);
    }
}
