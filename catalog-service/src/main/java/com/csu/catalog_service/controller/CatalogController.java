package com.csu.catalog_service.controller;


import com.csu.catalog_service.common.CommonResponse;
import com.csu.catalog_service.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://192.168.182.128:5173")
@RestController
@Validated
@RequestMapping("/api/categories")
public class CatalogController {

    @Autowired
    private CatalogService catalogService;

    @GetMapping("/flow")
    public CommonResponse<Object> getFlowWindow(@RequestParam("categoryId") String categoryId) {
        return catalogService.getProductNameByCategory(categoryId);
    }

    @GetMapping()
    public CommonResponse<Object> getCategory(@RequestParam("categoryId") String categoryId) {
        return catalogService.getCategory(categoryId);
    }

    @GetMapping("/product")
    public CommonResponse<Object> getCategoryProducts(@RequestParam("productId") String productId) {
        return catalogService.getProduct(productId);
    }

    @GetMapping("/product/item")
    public CommonResponse<Object> getItem(@RequestParam("itemId") String itemId) {
        return catalogService.getItem(itemId);
    }

    @GetMapping("/search")
    public CommonResponse<Object> getSearch(@RequestParam("keyword") String keyword) {
        return catalogService.getProductsByKeyword(keyword);
    }
}
