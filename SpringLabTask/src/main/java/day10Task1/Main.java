package day10Task1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		ApplicationContext context= new ClassPathXmlApplicationContext("day10Task1/application-context.xml");
		
		Company bean = context.getBean("company",Company.class);
		
		bean.display();

	}

}
