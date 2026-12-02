package com.exam4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
@PropertySource(value= {"classpath:com/exam4/application.properties"})
public class DeliveryController {

	@Value("${ApplicationName}")
	private String aName;
	
	@Value("${CompanyName}")
	private String cmName;
	
	@Value("${CustomerName}")
	private String csName;
	
	@Value("${OrderID}")
	private int oId;
	
	@Value("${ProductName}")
	private String pName;
	
	@Value("${ProductPrice}")
	private double price;
	
	@Value("${DeliveryCharge}")
	private double charge;
	
	@Value("${TaxPercentage}")
	private int tax;
	
	@Autowired
	@Qualifier("ex")
	DeliverySystem deliverySystem;
	public void display()
	{
		deliverySystem.delivery();
		
		System.out.println("Application name: "+aName);
		System.out.println("Company name: "+csName);
		System.out.println("Customer name: "+cmName);
		System.out.println("Order Id: "+oId);
		System.out.println("product name: "+pName);
		System.out.println("price: "+price);
		System.out.println("Tax: "+charge);
	}
	
}
