//src/main/java/com/example/food/pojo/User.java
package com.example.food.pojo;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import lombok.Data;

import java.io.Serializable;

@Entity(name = "fooduser")
@Data
public class User implements Serializable {
    @Id
    private Integer id;//用户ID
    private String account;//账号
    private String password;//密码
    private Integer roleId;//角色ID
    private String sex;
    private String phone;
    private String hobby;
}
