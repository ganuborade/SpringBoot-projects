package com.exam3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("com/exam3/application-context.xml");
		
		Employee bean = context.getBean("emp",Employee.class);
		System.out.println(bean);
		
		
		Cap bean1 = context.getBean("cab",Cap.class);
		Cap bean2 = context.getBean("cab",Cap.class);
		Cap bean3 = context.getBean("cab",Cap.class);
		
		System.out.println(bean1==bean2);
		System.out.println(bean2==bean3);
		System.out.println(bean1==bean3);
		
		
		bean1.setCabid(101);
		bean1.setDrivername("sam");
		bean1.setCabType("auto");
		bean1.setRate(45.0);
		
		bean2.setCabid(102);
		bean2.setDrivername("ak");
		bean2.setCabType("motor");
		bean2.setRate(75.0);
		
		bean3.setCabid(103);
		bean3.setDrivername("ganu");
		bean3.setCabType("service");
		bean3.setRate(25.0);
		
		
		
		System.out.println("Distance is 10km");
		System.out.println("Total fare cab 1: "+10*bean1.getRate());
		System.out.println("Total fare cab 2: "+10*bean2.getRate());
		System.out.println("Total fare cab 3: "+10*bean3.getRate());
	
		System.out.println(bean1);
		System.out.println(bean2);
		System.out.println(bean3);
	}

}
