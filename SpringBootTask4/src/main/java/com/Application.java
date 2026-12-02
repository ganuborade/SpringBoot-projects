package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
//@EnableConfigurationProperties(EmployeeConfig.class)
public class Application {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(Application.class, args);
		
		EmployeeConfig bean = context.getBean(EmployeeConfig.class);
		
		Department bean2 = context.getBean(Department.class);
		System.out.println(bean);
		
		
	}

}
