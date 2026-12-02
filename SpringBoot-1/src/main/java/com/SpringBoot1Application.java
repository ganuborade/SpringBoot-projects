package com;

import java.util.Arrays;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBoot1Application{

	public static void main(String[] args) {
		System.out.println("Main");
		SpringApplication.run(SpringBoot1Application.class, args);
		
		System.out.println("Hi");
	}

}
