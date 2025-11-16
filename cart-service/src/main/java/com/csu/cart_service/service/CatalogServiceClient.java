package com.csu.cart_service.service;


import com.csu.cart_service.common.CommonResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "catalog-service")
public interface CatalogServiceClient {


    @GetMapping("/flow")
    public CommonResponse<Object> getFlowWindow(@RequestParam("categoryId") String categoryId);

    @GetMapping()
    public CommonResponse<Object> getCategory(@RequestParam("categoryId") String categoryId);

    @GetMapping("/product")
    public CommonResponse<Object> getCategoryProducts(@RequestParam("productId") String productId);

    @GetMapping("/product/item")
    public CommonResponse<Object> getItem(@RequestParam("itemId") String itemId);

    @GetMapping("/search")
    public CommonResponse<Object> getSearch(@RequestParam("keyword") String keyword);
}
