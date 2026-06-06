package com.produits.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

	@Bean

	public ModelMapper modelMpapper() {
		return new ModelMapper();
	}

}
