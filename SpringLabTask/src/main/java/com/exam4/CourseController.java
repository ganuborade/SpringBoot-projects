package com.exam4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@PropertySource(value= {"classpath:com/exam4/application.properties"})
public class CourseController {

	@Value("${StudentName}")
	private String sname;
	@Value("${CourseName}")
	private String cname;
	@Value("${CourseFee}")
	private double fee;
	@Value("${NumberOfMonths}")
	private int nom;
	@Value("${GSTPercentage}")
	private int gst;
	@Value("${DiscountPercentage}")
	private int discount;
	@Value("${RegistrationFee}")
	private double registrationfees;
	
	@Autowired
	@Qualifier("spring")
	CourseFeeService courseFeeService;
	public void display()
	{
		courseFeeService.calculateFee();
		
		System.out.println("Student Name: "+sname);
		System.out.println("Course Name: "+cname);
		System.out.println("Fees: "+fee);
		System.out.println("number of months: "+nom);
		System.out.println("Tax: "+gst);
		System.out.println("Discount : "+discount);
		System.out.println("registration fees: "+registrationfees);
		
		double gsta=fee*gst/100;
		double discountA=fee*discount/100;
		double cfee=fee=gsta-discountA;
		double finalfee=cfee+registrationfees;
		
		System.out.println("gst amount: "+gsta);
		System.out.println("discount amount: "+discountA);
		System.out.println("Payble fee: "+cfee);
		System.out.println("Final amount: "+finalfee);
		
	}
	
}
