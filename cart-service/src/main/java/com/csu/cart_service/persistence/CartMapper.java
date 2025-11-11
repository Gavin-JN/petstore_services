package com.csu.cart_service.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.cart_service.entity.CartItem;
import org.springframework.stereotype.Repository;

@Repository
public interface CartMapper extends BaseMapper<CartItem> {
}
