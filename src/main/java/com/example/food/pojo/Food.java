//src/main/java/com/example/food/pojo/Food.java
package com.example.food.pojo;

import lombok.Data;
import jakarta.persistence.*;

import java.io.Serializable;

@Entity(name = "food")
@Data
public class Food implements Serializable {
    @Id
    private Integer id;
    private String fname;
    private String ftype;
    private String complexity;
    private String img;
    private String fdescribe;
    private String account;
    private String time;
    private Integer fcheck;
    private String inform;
}
