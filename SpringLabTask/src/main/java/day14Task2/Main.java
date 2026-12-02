package day14Task2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext ctx=new ClassPathXmlApplicationContext("day14Task2/application-context.xml");
		NotificationManager bean = ctx.getBean(NotificationManager.class);
		bean.display();
	}

}
