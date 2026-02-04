package com.example.food.service.impl;

import com.example.food.mapper.TypeMapper;
import com.example.food.pojo.Consult;
import com.example.food.pojo.Food;
import com.example.food.pojo.Type;
import com.example.food.pojo.User;
import com.example.food.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
@Component
@Service
public class TypeServiceImpl implements TypeService {
    @Autowired
    private TypeMapper typeMapper;

    public int addType(Type type){
        return typeMapper.addType(type);
    }

    public int updateType(Type type){
        return typeMapper.updateType(type);
    }

    public int deleteTypeById(String fid){
        return typeMapper.deleteTypeById(fid);
    }

    public Type findTypeById(String fid){
        return typeMapper.findTypeById(fid);
    }

    public List<Type> findAllTypes(Integer pageNum,Integer pageSize){
        return typeMapper.findAllTypes();
    }

    public List<Type> findTypeName(){
        return typeMapper.findTypeName();
    }

    public int checkFood(Food food){return typeMapper.checkFood(food);}

    public User findPassword(String account,String password){return typeMapper.findPassword(account,password);}
    public int updatePassword(User user){return typeMapper.updatePassword(user);}

    public List<Consult> findAllConsults(Integer pageNum, Integer pageSize){
        return typeMapper.findAllConsults();
    }
    public int addConsult(Consult consult){return typeMapper.addConsult(consult);}

    public int updateConsult(Consult consult){
        return typeMapper.updateConsult(consult);
    }

    public int deleteConsultById(String id){
        return typeMapper.deleteConsultById(id);
    }

    public Consult findConsultById(String id){
        return typeMapper.findConsultById(id);
    }

    public List<User> findAllUser(Integer pageNum, Integer pageSize,User user){
        return typeMapper.findAllUser(user);
    }

    public int deleteUserById(String id){
        return typeMapper.deleteUserById(id);
    }

    public List<Food> findAllFoods(Integer pageNum,Integer pageSize){return typeMapper.findAllFoods();}
}
