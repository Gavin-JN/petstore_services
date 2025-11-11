package com.csu.cart_service.persistence;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.cart_service.entity.Category;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryMapper extends BaseMapper<Category> {
}
