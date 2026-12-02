package com.exam2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context= new ClassPathXmlApplicationContext("com/exam2/application-context.xml");
//		
//		Course bean = context.getBean("course",Course.class);
//		System.out.println(bean);
		

		Order bean1 = context.getBean("order",Order.class);
		Order bean2 = context.getBean("order",Order.class);
		
		bean1.setOrderId(101);
		bean1.setOrderName("sam");
		bean1.setProductName("pizaa");
		bean1.setAmt(450.0);
		
		bean2.setOrderId(102);
		bean2.setOrderName("ganu");
		bean2.setProductName("roti");
		bean2.setAmt(750.0);
		
		System.out.println(bean1.hashCode()+"  "+bean2.hashCode());
		System.out.println(bean1==bean2);
		
		
	}

}
