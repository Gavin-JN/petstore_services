package com.csu.order_service.service;


import com.csu.order_service.common.CommonResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "cart-service")
public interface CartServiceClient {


    @GetMapping("/order")
    public CommonResponse<Object> getOrder();
}
