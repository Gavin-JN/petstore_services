package com.csu.order_service.controller;


import com.csu.order_service.common.CommonResponse;
import com.csu.order_service.service.CartServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://192.168.182.128:5173")
@RestController
@Validated
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private CartServiceClient cartServiceClient;

    @GetMapping
    public CommonResponse<Object> getOrder(){
        return cartServiceClient.getOrder();
    }
}
