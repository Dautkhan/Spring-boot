package kz.kbtu.hello;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class HelloApplicationTests {

	@Autowired
	BookServiceImpl bookServiceImpl;

	@Test
	void contextLoads() {
	}

}
