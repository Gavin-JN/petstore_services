package com.csu.gateway_service.config;

import com.csu.gateway_service.filter.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity // WebFlux 专属注解，开启 Security
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter; // 假设你的 JwtAuthFilter 已适配 WebFlux（实现 WebFilter）

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                // 关闭 CSRF（前后端分离必关）
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                // 关闭默认表单登录
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                // 关闭 HTTP Basic 认证
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                // 授权规则
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        // 公开接口放行
                        .pathMatchers("/api/accounts/sessions").permitAll()//当前是否登录
                        .pathMatchers(HttpMethod.GET,"/api/accounts").permitAll()//登录
                        .pathMatchers(HttpMethod.POST,"/api/accounts").permitAll()//注册
                        .pathMatchers(HttpMethod.GET,"/api/accounts/status").permitAll()//用户名是否存在
                        .pathMatchers("/api/accounts/oauth/**").permitAll()//第三方登录
                        .pathMatchers("/api/categories/**").permitAll()//商品信息
                        .pathMatchers("/api/photos").permitAll()//图片
                        // 其他接口需要认证（实际由 JWT 过滤器判断）
                        .anyExchange().authenticated()
                )
                // 将 JWT 过滤器加入 WebFlux 过滤链
                .addFilterBefore(jwtAuthFilter, SecurityWebFiltersOrder.AUTHENTICATION)
                .build();
    }
}