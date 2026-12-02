package springCoreProject;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		 
		ApplicationContext context=new AnnotationConfigApplicationContext(ShoppingConfigration.class);
		ShoppingApp bean = context.getBean("shoppingApp",ShoppingApp.class);
	
		System.out.println(bean);
	}
}
