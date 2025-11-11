package com.csu.order_service.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.*;

@Data
public class Cart implements Serializable {
    private Map<String, CartItem> itemMap = Collections.synchronizedMap(new HashMap<String, CartItem>());
    private List<CartItem> itemList = new ArrayList<CartItem>();

    public Map<String, CartItem> getItemMap() {
        return itemMap;
    }

    public void setItemMap(Map<String, CartItem> itemMap) {
        this.itemMap = itemMap;
    }

    public List<CartItem> getItemList() {
        return itemList;
    }

    public void setItemList(List<CartItem> itemList) {
        this.itemList = itemList;
    }
}
