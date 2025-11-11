package com.csu.cart_service.persistence;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.cart_service.entity.Item;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemMapper extends BaseMapper<Item> {
}
