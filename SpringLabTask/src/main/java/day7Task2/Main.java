package day7Task2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("day7Task2/application-context.xml");
		
		
		Restaurant bean = context.getBean("food",Restaurant.class);
		
		System.out.println(bean);
		
		System.out.println("Menu Item are:");
		bean.getMenuItems().stream().forEach(System.out::println);
		
		System.out.println("item Prices are :");
		bean.getItemPrices().forEach((key,value)->System.out.println(key+"---->"+value));
		
		
		
		
		
	}

}
