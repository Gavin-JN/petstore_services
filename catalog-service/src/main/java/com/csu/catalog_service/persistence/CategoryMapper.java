package com.csu.catalog_service.persistence;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.catalog_service.entity.Category;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryMapper extends BaseMapper<Category> {
}
