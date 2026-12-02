package day17Task1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("day17Task1/application-context.xml");
		RoomAllocationService bean = context.getBean("roomService",RoomAllocationService.class);
		
		bean.dispaly();
	}
}
