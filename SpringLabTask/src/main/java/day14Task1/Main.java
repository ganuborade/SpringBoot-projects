package day14Task1;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("day14Task1/application-context.xml");
		OrderService orderService = ctx.getBean(OrderService.class);
		orderService.display();
	}
}
