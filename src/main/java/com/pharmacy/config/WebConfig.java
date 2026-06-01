package com.pharmacy.config;

import com.pharmacy.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Spring MVC 配置类
 * 注册登录拦截器
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private LoginInterceptor loginInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")           // 拦截所有请求
                .excludePathPatterns(              // 排除以下路径
                        "/login",                  // 登录页面
                        "/doLogin",                // 登录请求
                        "/logout",                 // 退出登录
                        "/css/**",                 // 静态CSS
                        "/js/**",                  // 静态JS
                        "/images/**",              // 静态图片
                        "/error"                   // 错误页面
                );
    }
}
