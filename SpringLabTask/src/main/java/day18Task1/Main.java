package day18Task1;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) throws Exception {
		
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext();
	
		context.getEnvironment().setActiveProfiles("card");
		
		context.register(PaymentConfig.class);
		context.refresh();
		
		//With Interface
		PaymentService bean = context.getBean(PaymentService.class);
		bean.pay();
		
		
		 context.close();
	}
}
