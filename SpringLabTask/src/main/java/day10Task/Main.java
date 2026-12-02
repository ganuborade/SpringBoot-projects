package day10Task;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context= new ClassPathXmlApplicationContext("day10Task/application-context.xml");
		
		College bean = context.getBean("college",College.class);
		
		bean.display();

	}

}
