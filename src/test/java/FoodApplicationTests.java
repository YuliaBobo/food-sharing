//src/test/java/FoodApplicationTests.java
import com.example.food.pojo.Food;
import com.example.food.pojo.Type;
import com.example.food.service.FoodService;
import org.apache.ibatis.annotations.Mapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.RequestMapping;

import java.text.DateFormat;
import java.util.Date;

@ComponentScan("com.example.food.controller")
@ComponentScan("com.example.food")

@SpringBootTest
class FoodApplicationTests {
	@Test
	void contextLoads() {
	}
}
