package com.csu.catalog_service.persistence;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.catalog_service.entity.ItemQuantity;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemQuantityMapper extends BaseMapper<ItemQuantity> {
}
