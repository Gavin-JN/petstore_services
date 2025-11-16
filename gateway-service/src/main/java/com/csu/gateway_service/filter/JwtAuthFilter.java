package com.csu.gateway_service.filter;

import com.csu.gateway_service.common.CommonResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class JwtAuthFilter implements WebFilter {
    private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);
    private final JwtUtil jwtUtil;

    @Value("${jwt.public-paths:}")
    private List<String> publicPaths;

    // 构造器注入
    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String uri = request.getPath().toString();
        log.info("JwtAuthFilter executing for request: {}", uri);

        if ("OPTIONS".equals(exchange.getRequest().getMethod().name())){
            return chain.filter(exchange);
        }

        // 公开接口直接放行
        if (isPublicEndpoint(exchange)) {
            return chain.filter(exchange);
        }

        String authHeader = request.getHeaders().getFirst("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return sendErrorResponse(exchange, "缺少 token 或格式错误");
        }

        String token = authHeader.substring(7);
        try {
            // 验证 Token 并提取用户名
            String username = jwtUtil.extractUsername(token);
            if (!jwtUtil.validateToken(token)) {
                return sendErrorResponse(exchange, "Token 无效");
            }
            // 将用户名传递到下游服务
            exchange.getAttributes().put("X-USERNAME", username);
            log.debug("Token 验证通过，用户: {}", username);
        } catch (SignatureException | MalformedJwtException | ExpiredJwtException e) {
            log.warn("Token 无效: {}", e.getMessage());
            return sendErrorResponse(exchange, "Token 无效");
        } catch (Exception e) {
            log.error("服务器异常", e);
            return sendErrorResponse(exchange, "服务器异常");
        }

        return chain.filter(exchange);
    }

    private Mono<Void> sendErrorResponse(ServerWebExchange exchange, String message) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        exchange.getResponse().getHeaders().add("Content-Type", "application/json; charset=utf-8");

        CommonResponse<Object> errorResponse = new CommonResponse<>(1, message);
        ObjectMapper mapper = new ObjectMapper();
        byte[] bytes;
        try {
            bytes = mapper.writeValueAsBytes(errorResponse);
        } catch (Exception e) {
            log.error("响应序列化失败", e);
            bytes = "{\"code\":1,\"message\":\"服务器响应错误\"}".getBytes(StandardCharsets.UTF_8);
        }

        return exchange.getResponse().writeWith(
                Mono.just(exchange.getResponse().bufferFactory().wrap(bytes))
        );
    }

    private boolean isPublicEndpoint(ServerWebExchange exchange) {
        String uri = exchange.getRequest().getPath().toString();
        String method = exchange.getRequest().getMethod().name();;
        boolean isPublic = uri.contains("/api/accounts/sessions") // 或更严格的匹配，如 startsWith
                || (uri.contains("/api/accounts") && ("POST".equals(method) || "GET".equals(method)))
                || (uri.contains("/api/accounts/status") && "GET".equals(method))
                || uri.contains("/api/categories")
                || uri.contains("/api/photos")
                || uri.contains("/api/oauth");

        System.out.println("===== 请求调试信息 =====");
        // 获取完整请求 URI（包含协议、域名、端口、路径、参数）
        System.out.println("getRequestURI: " + exchange.getRequest().getURI());
        // 获取请求路径（不含协议、域名、端口，如 /api/accounts/sessions）
        System.out.println("getPath: " + exchange.getRequest().getPath().value());
        // 获取上下文路径（网关通常为空，微服务部署时可能有，如 /gateway）
        System.out.println("contextPath: " + exchange.getRequest().getPath().contextPath().value());
        // 获取请求方法（如 POST、GET）
        System.out.println("请求方法: " + exchange.getRequest().getMethod());
        //是否公开接口
        System.out.println("是否公开接口: "+ isPublic);
        // 获取 Authorization 头
        System.out.println("Authorization头: " + exchange.getRequest().getHeaders().getFirst("Authorization"));
        System.out.println("=======================");

        return isPublic;
    }
}