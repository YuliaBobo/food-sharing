package com.example.food.service.impl;


import com.example.food.mapper.LoginMapper;
import com.example.food.pojo.User;
import com.example.food.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
public class LoginServiceImpl implements LoginService {
    @Autowired
    private LoginMapper loginMapper;
    @Cacheable(cacheNames = "login")//缓存登录信息!!!!!!
    public User login(User user){
        return loginMapper.login(user);
    }

    public int register(User user){
        return loginMapper.register(user);
    }

    public int updateuser(User user){
        return loginMapper.updateuser(user);
    }

    public User finduserByaccount(String account){
        return loginMapper.finduserByaccount(account);
    }

    public int deleteuserByaccount(String account){
        return loginMapper.deleteuserByaccount(account);
    }

}
