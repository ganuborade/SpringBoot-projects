package com.exam4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import day14Task1.OrderService;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("com/exam4/application-context.xml");
	
//		OrderSystem bean = context.getBean(OrderSystem.class);
		
//		DeliveryController bean = context.getBean(DeliveryController.class);
		
//		FareController bean = context.getBean(FareController.class);
		
		CourseController bean = context.getBean(CourseController.class);
		bean.display();
	}

}
