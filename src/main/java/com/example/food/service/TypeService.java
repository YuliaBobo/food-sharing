package com.example.food.service;

import com.example.food.pojo.Food;
import com.example.food.pojo.Consult;
import com.example.food.pojo.Type;
import com.example.food.pojo.User;

import java.util.List;
public interface TypeService {
    int addType(Type type);

    int updateType(Type type);

    int deleteTypeById(String fid);

    Type findTypeById(String fid);

    List<Type> findAllTypes(Integer pageNum,Integer pageSize);
    List<Type> findTypeName();//查询美食类型
    int checkFood(Food food);
    User findPassword(String account,String password);//管理员修改账号密码
    int updatePassword(User user);

    List<Consult> findAllConsults(Integer pageNum,Integer pageSize);
    int addConsult(Consult consult);

    int updateConsult(Consult consult);

    int deleteConsultById(String id);

    Consult findConsultById(String id);

    List<User> findAllUser(Integer pageNum, Integer pageSize,User user);

    int deleteUserById(String id);
    List<Food> findAllFoods(Integer pageNum,Integer pageSize);

}
