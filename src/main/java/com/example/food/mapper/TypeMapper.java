//src/main/java/com/example/food/mapper/TypeMapper.java
package com.example.food.mapper;

import com.example.food.pojo.Consult;
import com.example.food.pojo.Food;
import com.example.food.pojo.Type;
import com.example.food.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;
@Mapper
public interface TypeMapper {
    @Insert("insert into foodtype(fid,fname,ftime)" +
            "values(#{fid},#{fname},#{ftime})")
    int addType(Type type);

    @Update("update foodtype set fname=#{fname},ftime=#{ftime} where fid=#{fid}")
    int updateType(Type type);

    @Delete("delete from foodtype where fid=#{fid}")
    int deleteTypeById(String fid);

    @Select("select * from foodtype where fid = #{fid}")
    Type findTypeById(String fid);

    @Select("select * from foodtype")
    List<Type> findAllTypes();

    @Select("select fname from foodtype")
    List<Type> findTypeName();

    @Update("update food set inform=#{inform},fcheck=#{fcheck} where id=#{id}")
    int checkFood(Food food);

    @Select("select * from fooduser where account=#{account} and password=#{password}")
    User findPassword(String account,String password); //验证管理员原密码

    @Update("update fooduser set password=#{password} where account=#{account}")
    int updatePassword(User user);// 更新管理员密码

    @Select("select * from foodconsult")
    List<Consult> findAllConsults();
    @Insert("insert into foodconsult(id,title,text)" +
            "values(#{id},#{title},#{text})")
    int addConsult(Consult consult);

    @Update("update foodconsult set title=#{title},text=#{text} where id=#{id}")
    int updateConsult(Consult consult);

    @Delete("delete from foodconsult where id=#{id}")
    int deleteConsultById(String id);

    @Select("select * from foodconsult where id = #{id}")
    Consult findConsultById(String id);

    @Select("select * from fooduser where roleId=#{roleId}")
    List<User> findAllUser(User user);

    @Delete("delete from fooduser where id=#{id}")//删除用户
    int deleteUserById(String id);

    @Select("select * from food")
    List<Food> findAllFoods();

}
