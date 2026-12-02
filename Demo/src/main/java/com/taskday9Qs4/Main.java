package com.taskday9Qs4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		
		ApplicationContext context=new ClassPathXmlApplicationContext("com/taskday9Qs4/application-context.xml");
		Book bean = context.getBean("book",Book.class);
		System.out.println(bean);
	}
}
