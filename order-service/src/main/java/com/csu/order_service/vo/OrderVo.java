package com.csu.order_service.vo;


import com.csu.order_service.entity.User;

public class OrderVo {
    private CartVo cart;
    private User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public CartVo getCart() {
        return cart;
    }

    public void setCart(CartVo cart) {
        this.cart = cart;
    }
}
