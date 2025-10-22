package com.lsx.admin.config;

import com.lsx.admin.interceptor.LoginInterceptor;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcRegistrations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter;

/**
 * @Author:lsx
 * @Date:2025/10/14
 * @Description:boot-05-web-admin
 *
 * 1、编写一个拦截器实现HandleInterceptor接口
 * 2、拦截器注册到容器中（实现WebMvcConfigurer的addInterceptors）
 * 3、指定拦截规则【如果是拦截所有，静态资源也会全部被拦截】
 *
 * @EnableWebMvc:全面接管
 */
//@EnableWebMvc
@Configuration
public class AdminWebConfig implements WebMvcConfigurer {

    /**
     * 定义静态资源行为
     * @param registry
     */
/*     @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/")
                .resourceChain(true);
    } */

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns("/", "/login","/css/**","/fonts/**","/images/**",
                        "/js/**","/favicon.ico","/actuator/**");
    }

    @Override
    public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
        configurer.mediaType("css", MediaType.valueOf("text/css"));
    }

    //@Bean
    //public WebMvcRegistrations webMvcRegistrations() {
    //    return new WebMvcRegistrations(){
    //        @Override
    //        public RequestMappingHandlerAdapter getRequestMappingHandlerAdapter() {
    //            return null;
    //        }
    //    };
    //}


}
