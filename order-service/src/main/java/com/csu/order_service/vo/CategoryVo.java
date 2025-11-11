package com.csu.order_service.vo;


import com.csu.order_service.entity.Product;
import lombok.Data;

import java.util.List;

@Data
public class CategoryVo {

    private String categoryId;

    private String categoryName;

    private List<Product> productList;


    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

}
