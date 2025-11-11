package com.csu.gateway_service.filter;


import com.csu.gateway_service.common.CommonResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException, IOException {
        String authHeader = request.getHeader("Authorization");

        System.out.println("JwtAuthFilter executing for request: " + request.getRequestURI());

        if (isPublicEndpoint(request)) {
            filterChain.doFilter(request, response);
            return;
        }

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            System.out.println("aaa-----");
            String token = authHeader.substring(7);
            String username="";
            try{
                username = jwtUtil.extractUsername(token);
                System.out.println("username: " + username);
                if(!jwtUtil.validateToken(token)) {
                    System.out.println("bbb----");
                    sendErrorResponse(response,"Token 无效");
                    return;
                }
            } catch (SignatureException | MalformedJwtException | ExpiredJwtException e) {
                // 这些异常都是来自 JWT 解析失败
                sendErrorResponse(response,"Token 无效");
                return;
            } catch (Exception e) {
                sendErrorResponse(response,"服务器异常");
                return;
            }

            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    username, null, new ArrayList<>()); // 权限可以为空，或你提取出来传进去
            SecurityContextHolder.getContext().setAuthentication(authentication);

        }
        else if(authHeader == null ) {
            sendErrorResponse(response,"缺少 token");
            return;
        }
        filterChain.doFilter(request, response);
    }

    private void sendErrorResponse(HttpServletResponse response, String message) throws IOException {
        response.setStatus(200);
        response.setContentType("application/json; charset=utf-8");

        CommonResponse<Object> errorResponse=new CommonResponse<>(
                1,message
        );

        ObjectMapper mapper=new ObjectMapper();
        response.getWriter().write(mapper.writeValueAsString(errorResponse));

    }

    private boolean isPublicEndpoint(HttpServletRequest request) {
        String uri = request.getRequestURI();
        String method = request.getMethod();

        boolean isPublic = uri.contains("/api/name")
                || (uri.contains("/api/account") && ("POST".equals(method) || "GET".equals(method)))
                || (uri.contains("/api/user") && "POST".equals(method))
                || uri.contains("/api/category")
                || uri.contains("/api/photo")
                || uri.contains("/api/oauth/render")
                || uri.contains("/api/oauth/callback")
                || uri.contains("/api/oauth/redirect");

        System.out.println("===== 请求调试信息 =====");
        System.out.println("getRequestURI: " + request.getRequestURI());
        System.out.println("getServletPath: " + request.getServletPath());
        System.out.println("getContextPath: " + request.getContextPath());
        System.out.println("请求方法: " + request.getMethod());
        System.out.println("是否是公开接口: " + isPublic);
        System.out.println("Authorization头: " + request.getHeader("Authorization"));
        System.out.println("=======================");

        return isPublic;
    }


}
