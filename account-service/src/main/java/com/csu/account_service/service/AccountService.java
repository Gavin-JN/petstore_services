package com.csu.account_service.service;


import com.csu.account_service.common.CommonResponse;
import com.csu.account_service.entity.Account;
import com.csu.account_service.entity.User;

import java.security.NoSuchAlgorithmException;

public interface AccountService {

    //用户名是否存在
    public CommonResponse<Object> isNameExit(String name);

    //注册
    public CommonResponse<Object> register(User user) throws NoSuchAlgorithmException ;

    //登录验证
    public CommonResponse<Object> login(Account account) throws NoSuchAlgorithmException;

    //查找用户信息
    public CommonResponse<Object> getUser(String username);

    //更新用户信息
    public CommonResponse<Object> update(User user) ;

    //退出
    public CommonResponse<Object> signOut();

    //是否登录

    public void changeIfLogin();
    public CommonResponse<Object> ifLogin() ;

    public boolean ifFindUsername(String username) ;

    public boolean insertUserB(User user) ;
}
