package com.csu.gateway_service.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 匹配所有接口
                .allowedOriginPatterns("*") // 允许所有来源，如果你想限制，就写成 http://localhost:5173
                .allowedMethods("*") // 允许 GET、POST 等方法
                .allowedHeaders("*")
                .allowCredentials(true); // 允许携带 cookie
    }
}
