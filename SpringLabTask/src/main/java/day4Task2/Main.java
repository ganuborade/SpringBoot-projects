package day4Task2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("day4Task2/application-context.xml");
		Order bean = context.getBean("order",Order.class);		
		bean.display();
//		System.out.println(bean);
		
		Order bean1 = context.getBean("order1",Order.class);	
		bean1.display();
	}

}
