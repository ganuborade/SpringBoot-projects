package com.taskday9Qs1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClassMain {

	public static void main(String[] args) 
	{
		ApplicationContext context=new ClassPathXmlApplicationContext("com/taskday9Qs1/application-context.xml");

		Employee bean = context.getBean("employee",Employee.class);
		
		System.out.println(bean);
	}

}
