package day4Task;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("day4Task/application-context.xml");
		Employee bean = context.getBean("emp",Employee.class);
	    System.out.println(bean);
	}
}
