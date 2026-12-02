package com.exam;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("com/exam/application-context.xml");
//		Product bean = context.getBean("product",Product.class);
//		Employee bean = context.getBean("emp",Employee.class);
//		Car bean = context.getBean("car",Car.class);
		Mobile bean = context.getBean("mobile",Mobile.class);
		System.out.println(bean);
	}

}
