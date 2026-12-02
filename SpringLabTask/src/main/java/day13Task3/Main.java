package day13Task3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		
		//ApplicationContext context =new AnnotationConfigApplicationContext("day13Task3"); 
		 ApplicationContext context =new ClassPathXmlApplicationContext("day13Task3/application-context.xml");
	        
	        Course bean = context.getBean("course", Course.class);
	        
	        System.out.println(bean);
	}

}
