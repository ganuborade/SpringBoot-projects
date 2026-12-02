package day15Task1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		
		ApplicationContext context=new ClassPathXmlApplicationContext("day15Task1/application-context.xml");

		FoodOrder bean = context.getBean(FoodOrder.class);
	
		bean.display();
	}

}
