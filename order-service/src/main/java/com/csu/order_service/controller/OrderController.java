package com.csu.order_service.controller;


import com.csu.order_service.common.CommonResponse;
import com.csu.order_service.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://192.168.182.128:5173")
@RestController
@Validated
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private CartService cartService;

    @GetMapping("/order")
    public CommonResponse<Object> getOrder(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return cartService.getOrder(username);
    }
}
