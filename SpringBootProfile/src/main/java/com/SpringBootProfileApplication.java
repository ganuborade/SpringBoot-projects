package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class SpringBootProfileApplication {

	@Autowired
	Environment environment;
	
	@Bean
	@ConfigurationProperties(prefix = "univercity")
	public Univercity univercity()
	{
		Univercity univercity=new Univercity();
		univercity.setId(environment.getProperty("univercity.id"));
		univercity.setName(environment.getProperty("univercity.name"));
		univercity.setAddress(environment.getProperty("student.address"));
		
		return univercity;
	}
	public static void main(String[] args) 
	{
		ApplicationContext context=SpringApplication.run(SpringBootProfileApplication.class, args);
	
		Student bean = context.getBean(Student.class);
		
		Univercity bean2 = context.getBean(Univercity.class);
		
		System.out.println(bean);
		System.out.println(bean2);
		
		String grade = bean.calculateGrade();
		System.out.println(bean.getName()+" grade is: "+grade);
		
	}

}
