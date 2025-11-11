package com.csu.photo_service.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.csu.photo_service.entity.Photo;
import org.springframework.stereotype.Repository;

@Repository
public interface PhotoMapper extends BaseMapper<Photo> {
}
