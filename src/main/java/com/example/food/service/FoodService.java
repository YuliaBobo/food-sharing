package com.example.food.service;

import com.example.food.pojo.Food;
import com.example.food.pojo.User;

import java.util.List;

public interface FoodService {
    int addFood(Food food);

    int updateFood(Food food);

    int deleteFoodById(String id);

    Food findFoodById(String id);

    List<Food> findAllFoods(Integer pageNum,Integer pageSize,String account);

    User findAllUser(String account);
    int updateUser(User user);

    User findPassword(String account,String password);
    int updatePassword(User user);
}
