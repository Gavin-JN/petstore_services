package com.csu.account_service.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csu.account_service.common.CommonResponse;
import com.csu.account_service.entity.Account;
import com.csu.account_service.entity.User;
import com.csu.account_service.persistence.AccountMapper;
import com.csu.account_service.persistence.UserMapper;
import com.csu.account_service.service.AccountService;
import com.csu.account_service.util.HashPassword;
import com.csu.account_service.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.NoSuchAlgorithmException;

@Service("accountService")
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountMapper accountMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    HashPassword hashPassword;

    @Autowired
    JwtUtil jwtUtil;

    private boolean isLogin=false;

    @Override
    public CommonResponse<Object> isNameExit(String name) {
        QueryWrapper<Account> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", name);
        boolean isExit=accountMapper.exists(queryWrapper);
        if(isExit){
            return CommonResponse.createForError("exited");
        }else {
            return CommonResponse.createForSuccessMessage("not exit");
        }
    }

    @Override
    public CommonResponse<Object> register(User user) throws NoSuchAlgorithmException {
        Account account = new Account();
        account.setUsername(user.getUsername());
        String salt=hashPassword.saltGener();
        account.setSalt(salt);
        account.setPassword(hashPassword.SHA256Gener(user.getPassword(),salt));
        user.setPassword(null);
        if (accountMapper.insert(account)>0&&userMapper.insert(user)>0){
            return CommonResponse.createForSuccess(user,"register success");
        }
        else {
            return CommonResponse.createForError("register failed");
        }
    }

    @Override
    public CommonResponse<Object> login(Account account) throws NoSuchAlgorithmException {
        QueryWrapper<Account> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", account.getUsername());
        Account account1=accountMapper.selectOne(queryWrapper);
        if(account1==null){
            return CommonResponse.createForError("username not exit");
        }
        String salt = account1.getSalt();
        String password=account1.getPassword();
        String hashPsd= hashPassword.SHA256Gener(account.getPassword(),salt);

        QueryWrapper<User> queryWrapper1 = new QueryWrapper<>();
        queryWrapper1.eq("username", account.getUsername());
        User user1=userMapper.selectOne(queryWrapper1);
        if(hashPsd.equals(password)){
            String token= jwtUtil.generateToken(user1.getUsername());
            isLogin=true;
            return CommonResponse.createForSuccess(user1,"Login success",token);
        }
        else {
            return CommonResponse.createForError("password does not match");
        }
    }

    @Override
    public CommonResponse<Object> getUser(String username)
    {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        User user=userMapper.selectOne(queryWrapper);
        if(user==null){
            return CommonResponse.createForError("user not exit");
        }
        return CommonResponse.createForSuccess(user);
    }

    @Override
    public CommonResponse<Object> update(User user) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", user.getUsername());
        User user1=userMapper.selectOne(queryWrapper);
        user.setCartItemNum(user1.getCartItemNum());
        int right=userMapper.update(user,queryWrapper);
        if(right==1){
            return CommonResponse.createForSuccess(user,"update success");
        }else {
            return CommonResponse.createForError("update failed");
        }
    }

    @Override
    public CommonResponse<Object> signOut() {
        isLogin=false;
        return CommonResponse.createForSuccessMessage("Sign out success");
    }

    @Override
    public CommonResponse<Object> ifLogin() {
        return CommonResponse.createForSuccess(isLogin);
    }

    @Override
    public boolean ifFindUsername(String username) {
        QueryWrapper<Account> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        boolean isExit=accountMapper.exists(queryWrapper);
        return isExit;
    }

    @Override
    public boolean insertUserB(User user) {
        Account account=new Account();
        account.setUsername(user.getUsername());
        return userMapper.insert(user)>0&&accountMapper.insert(account)>0;
    }

    @Override
    public  void changeIfLogin()
    {
        isLogin=!isLogin;
    }

}
