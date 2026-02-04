//src/main/java/com/example/food/mapper/LoginMapper.java
package com.example.food.mapper;

import com.example.food.pojo.User;
import org.apache.ibatis.annotations.*;
@Mapper
public interface LoginMapper {
    @Select("select * from fooduser where account=#{account} and password=#{password} and roleId=#{roleId}")
    User login(User user);//数据库验证（LoginMapper）

    @Insert("insert into fooduser(account,password,roleId) values(#{account},#{password},#{roleId})")
    int register(User user);

    @Update("update fooduser set password=#{password},img=#{img} where account=#{account}")
    int updateuser(User user);

    @Select("select * from fooduser where account=#{account}")
    User finduserByaccount(String account);

    @Delete("delete from fooduser where account=#{account}")
    int deleteuserByaccount(String account);
}
