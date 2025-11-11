package com.csu.cart_service.persistence;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.cart_service.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper extends BaseMapper<User> {
}
