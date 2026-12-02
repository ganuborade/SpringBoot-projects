package day17Task2;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
	

		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext();
	
		context.getEnvironment().setActiveProfiles("dev");
		
		context.register(AppConfigration.class);
		context.refresh();
		
		Payment bean = context.getBean(Payment.class);
		
		bean.processPayment();
		
		context.close();
	
		
	}

}
