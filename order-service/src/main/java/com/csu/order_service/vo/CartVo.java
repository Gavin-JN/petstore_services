package com.csu.order_service.vo;


import com.csu.order_service.entity.Cart;
import com.csu.order_service.entity.Item;
import lombok.Data;

import java.util.List;

@Data
public class CartVo {
    //    private List<Item> itemList;
    private String username;
    private Cart cart;
    private List<Item> items;
    private double total;

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
}

