//src/main/java/com/example/food/pojo/Consult.java
package com.example.food.pojo;

import lombok.Data;
import jakarta.persistence.*;

import java.io.Serializable;

@Entity(name = "foodconsult")
@Data
public class Consult implements Serializable {
    @Id
    private Integer id;
    private String title;
    private String text;
}
