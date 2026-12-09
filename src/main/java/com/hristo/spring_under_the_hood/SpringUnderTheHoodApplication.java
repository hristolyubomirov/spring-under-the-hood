package com.hristo.spring_under_the_hood;

import com.hristo.spring_under_the_hood.BeanLifecycleProblem.DatabaseService;
import com.hristo.spring_under_the_hood.BeanLifecycleProblem.StartApp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringUnderTheHoodApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringUnderTheHoodApplication.class, args);
	}



}
