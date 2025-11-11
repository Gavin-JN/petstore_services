package com.csu.cart_service.persistence;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.cart_service.entity.ItemQuantity;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemQuantityMapper extends BaseMapper<ItemQuantity> {
}
