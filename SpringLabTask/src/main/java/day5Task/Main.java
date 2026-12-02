package day5Task;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("day5Task/application-context.xml");
		Hospital bean = context.getBean("hospital",Hospital.class);
		System.out.println(bean);
	}

}
