package day13Task2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 ApplicationContext context = new ClassPathXmlApplicationContext("day13Task2/application-context.xml");
	        
	        Employee bean = context.getBean(Employee.class);
	        
	        System.out.println(bean);
	}

}
