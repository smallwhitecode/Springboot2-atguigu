package com.lsx.admin.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.servlet.http.HttpServletRequest;

/**
 * @Author:lsx
 * @Date:2025/10/15
 * @Description:boot-05-web-admin
 * 处理整个web controller的异常
 */
@Slf4j
@ControllerAdvice
public class GlobalException {

    @ExceptionHandler({ArithmeticException.class, NullPointerException.class})
    public String handleArithException(Exception e) {

        log.error("异常是：{}", e);
        return "login";
    }
}
