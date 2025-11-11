package com.csu.order_service.persistence;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.order_service.entity.ItemQuantity;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemQuantityMapper extends BaseMapper<ItemQuantity> {
}
