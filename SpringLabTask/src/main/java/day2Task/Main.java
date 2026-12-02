package day2Task;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context= new ClassPathXmlApplicationContext("day2Task/application-context.xml");
		
		Employee bean = context.getBean("emp",Employee.class);
		System.out.println(bean);
	}

}
