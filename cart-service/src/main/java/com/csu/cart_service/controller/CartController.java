package com.csu.cart_service.controller;


import com.csu.cart_service.common.CommonResponse;
import com.csu.cart_service.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@Validated
@RequestMapping("/api/carts")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public CommonResponse<Object> getCart() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return cartService.getCartByUsername(username);
    }

    @PutMapping
    public CommonResponse<Object> updateCart(@RequestParam("itemId") String itemId, @RequestParam("quantity") String quantity)
    {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return cartService.updateCartItem(username, itemId, quantity);
    }

    @PostMapping
    public CommonResponse<Object> addItem(@RequestParam("itemId") String itemId)
    {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return cartService.addItem(username, itemId);
    }

    @DeleteMapping
    public CommonResponse<Object> removeItem(@RequestParam("itemId") String itemId)
    {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return cartService.removeItem(username, itemId);
    }

    @PostMapping("/blank")
    public CommonResponse<Object> clearCart()
    {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return cartService.clearCart(username);
    }

    @GetMapping("/list")
    public CommonResponse<Object> getFaverList()
    {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return cartService.getFaverList(username);
    }

    @GetMapping("/order")
    public CommonResponse<Object> getOrder(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return cartService.getOrder(username);
    }


}
