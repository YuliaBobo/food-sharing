//src/main/java/com/example/food/pojo/Type.java
package com.example.food.pojo;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import lombok.Data;

import java.io.Serializable;

@Entity(name = "foodtype")
@Data
public class Type implements Serializable {
    @Id
    private String fid;
    private String fname;
    private String ftime;

    public Type(String fid, String fname, String ftime) {
        this.fid=fid;
        this.fname=fname;
        this.ftime=ftime;
    }

    public Type() {

    }
}
