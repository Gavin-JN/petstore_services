package com.csu.account_service.persistence;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csu.account_service.entity.Account;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountMapper extends BaseMapper<Account> {
}
