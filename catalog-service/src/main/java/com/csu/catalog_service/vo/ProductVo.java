package com.csu.catalog_service.vo;


import com.csu.catalog_service.entity.Item;
import lombok.Data;

import java.util.List;

@Data
public class ProductVo {

    private String productId;
    private String categoryId;
    private String productName;

    private List<Item> itemList;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public List<Item> getItemList() {
        return itemList;
    }

    public void setItemList(List<Item> itemList) {
        this.itemList = itemList;
    }
}
