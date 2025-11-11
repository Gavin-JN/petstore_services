package com.csu.order_service.service;


import com.csu.order_service.common.CommonResponse;

public interface CartService {

    //通过用户名得到该用户的购物车信息
    public CommonResponse<Object> getCartByUsername(String username);

    //清空该用户的购物车
    public CommonResponse<Object> clearCart(String username);

    //根据用户名得到用户的喜欢列表
    public CommonResponse<Object> getFaverList(String username);

    //添加商品（一次添加一个）
    public CommonResponse<Object> addItem(String username,String itemId);

    //删除商品（一次删除全部）
    public CommonResponse<Object> removeItem(String username,String itemId);

    //根据用户对购物车信息的修改更新数据库中购物车的信息，同时返回目前购物车的总价
    public CommonResponse<Object> updateCartItem(String username, String itemId, String quantity);

    //得到展示订单需要的信息
    public CommonResponse<Object> getOrder(String username);
}
