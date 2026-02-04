// src/main/java/com/example/food/mapper/FoodMapper.java
package com.example.food.mapper;

import com.example.food.pojo.Food;
import com.example.food.pojo.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface FoodMapper {

    // 修正后的addFood方法，使用正确的INSERT语句
    @Insert("INSERT INTO food (fname, ftype, complexity, img, fdescribe, account, time, fcheck, inform) " +
            "VALUES (#{fname}, #{ftype}, #{complexity}, #{img}, #{fdescribe}, #{account}, #{time}, #{fcheck}, #{inform})")
    int addFood(Food food); // 美食信息添加


    @Update("update food set fname=#{fname},ftype=#{ftype},complexity=#{complexity},img=#{img},fdescribe=#{fdescribe},account=#{account},time=#{time} where id=#{id}")
    int updateFood(Food food);

    @Delete("delete from food where id=#{id}")
    int deleteFoodById(String id);

    @Select("select * from food where id = #{id}")
    Food findFoodById(String id);

    @Select("select * from food where account=#{account}")
    List<Food> findAllFoods(String account);

    @Select("select * from fooduser where account=#{account}")
    User findAllUser(String account);

    @Update("update fooduser set sex=#{sex},phone=#{phone},hobby=#{hobby} where account=#{account}")
    int updateUser(User user);

    @Select("select * from fooduser where account=#{account} and password=#{password}")
    User findPassword(String account,String password);

    @Update("update fooduser set password=#{password} where account=#{account}")
    int updatePassword(User user);
}