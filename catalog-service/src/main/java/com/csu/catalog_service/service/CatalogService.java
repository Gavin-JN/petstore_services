package com.csu.catalog_service.service;


import com.csu.catalog_service.common.CommonResponse;
import com.csu.catalog_service.entity.Item;
import com.csu.catalog_service.entity.Product;

import java.util.List;

public interface CatalogService {


    //获取指定 categoryId 的 product和其他信息
    public CommonResponse<Object> getCategory(String categoryId);

    //根据productid得到product列表
    public CommonResponse<Object> getProduct(String productId);

    //根据itemid得到item列表
    public CommonResponse<Object> getItem(String itemId);

    //该方法用于关键字搜索product
    public CommonResponse<Object> getProductsByKeyword(String keyword);

    //该方法用于首页的鼠标悬浮框
    public CommonResponse<Object> getProductNameByCategory(String category);





    public Item getItemByItemId(String itemId);


    public List<Product> getProductByCategoryId(String categoryName);


    public Product getProductByProductId(String productId);
}
