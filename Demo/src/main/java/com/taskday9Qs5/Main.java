package com.taskday9Qs5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class Main {

	public static void main(String[] args) {
		
		ApplicationContext context=new ClassPathXmlApplicationContext("com/taskday9Qs5/application-context.xml");
		ToyCar bean = context.getBean("toyCar",ToyCar.class);
		
		bean.display();
//		System.out.println(bean);
	}

}
