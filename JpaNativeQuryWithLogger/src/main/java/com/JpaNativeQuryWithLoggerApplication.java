package com;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.entity.Doctor;
import com.service.DoctorService;

@SpringBootApplication
public class JpaNativeQuryWithLoggerApplication {

	private static final Logger logger=LoggerFactory.getLogger(DoctorService.class);
	
	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(JpaNativeQuryWithLoggerApplication.class, args);
	
		logger.info("Welcome to Application");
		DoctorService bean = context.getBean(DoctorService.class);
		
		Doctor d=new Doctor("ak","Genral Surgen",3,500.0,"Aster","Hyd");
		
		Doctor insertData = bean.insertData(d);
		if(insertData!=null)
		{
			System.out.println();
			logger.info("Data inserted successfully");
		}
		else
		{
			logger.warn("Something went wrong plese try agin leter..");
		}
	}

}
