package com.example.food.service.impl;

import com.example.food.mapper.FoodMapper;
import com.example.food.pojo.Food;
import com.example.food.pojo.User;
import com.example.food.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FoodServiceImpl implements FoodService {
    @Autowired
    private FoodMapper foodMapper;

    public int addFood(Food food){
        return foodMapper.addFood(food);
    }

    public int updateFood(Food food){
        return foodMapper.updateFood(food);
    }

    public int deleteFoodById(String id){
        return foodMapper.deleteFoodById(id);
    }

    public Food findFoodById(String id){
        return foodMapper.findFoodById(id);
    }

    public List<Food> findAllFoods(Integer pageNum,Integer pageSize,String account){
        return foodMapper.findAllFoods(account);
    }

    public User findAllUser(String account){return foodMapper.findAllUser(account);}
    public int updateUser(User user){return foodMapper.updateUser(user);}

    public User findPassword(String account,String password){return foodMapper.findPassword(account,password);}
    public int updatePassword(User user){return foodMapper.updatePassword(user);}
}

