package com.example.food.service;

import com.example.food.pojo.User;
public interface LoginService {//调用LoginService的login方法验证用户信息
    User login(User user);

    int register(User user);

    int updateuser(User user);

    User finduserByaccount(String account);

    int deleteuserByaccount(String account);

}
