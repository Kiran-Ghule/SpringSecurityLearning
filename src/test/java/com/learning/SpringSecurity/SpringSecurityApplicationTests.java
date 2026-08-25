package com.learning.SpringSecurity;

import com.learning.SpringSecurity.Entities.User;
import com.learning.SpringSecurity.Services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class SpringSecurityApplicationTests {

	@Autowired
	private JwtService jwtService;
//
//	@Test
//	void contextLoads() {
//		User user = new User(2L,"mail@gmail.com","pass","Raja");
//
//		String token = jwtService.generateToken(user);
//
//		System.out.println(token);
//
//		Long id = jwtService.getUserId(token);
//		System.out.println(id);
//	}






}
