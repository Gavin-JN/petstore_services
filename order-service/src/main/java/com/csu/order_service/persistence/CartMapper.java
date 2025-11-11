package com.csu.order_service.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.order_service.entity.CartItem;
import org.springframework.stereotype.Repository;

@Repository
public interface CartMapper extends BaseMapper<CartItem> {
}
