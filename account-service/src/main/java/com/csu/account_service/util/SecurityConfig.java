package com.csu.account_service.util;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,JwtAuthFilter jwtAuthFilter) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource())) // ⭐添加这句
                .csrf(csrf-> csrf.disable())
                .authorizeHttpRequests(auth->auth

                        // 公开接口放行
                        .requestMatchers("/api/accounts/sessions").permitAll()//当前是否登录
                        .requestMatchers(HttpMethod.GET,"/api/accounts").permitAll()//登录
                        .requestMatchers(HttpMethod.POST,"/api/accounts").permitAll()//注册
                        .requestMatchers(HttpMethod.GET,"/api/accounts/status").permitAll()//用户名是否存在
                        .requestMatchers("/api/accounts/oauth/**").permitAll()//第三方登录
                        .requestMatchers("/api/categories/**").permitAll()//商品信息
                        .requestMatchers("/api/photos").permitAll()//图片
                        // 其他接口需要认证（实际由 JWT 过滤器判断）
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable);
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(List.of("*")); // 或写具体地址，如 ：http://localhost:5173
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true); // 如果你前端用的是 withCredentials

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
