package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class App {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(App.class, args);
		
		
		 System.out.println("Welcome to Online Food Delivery System");
		 FoodOrder bean = context.getBean("foodOrder",FoodOrder.class);
		 bean.processOrder();
	}

	
}
