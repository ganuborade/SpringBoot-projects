package day3Task;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("day3Task/application-context.xml");
//		BankCustomer bean = context.getBean("bank",BankCustomer.class);
		
		Doctor bean = context.getBean("doctor",Doctor.class);
		System.out.println(bean);
	}

}
