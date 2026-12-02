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
public class FareController {

	@Value("${PassengerName}")
	private String pname;
	@Value("${Source}")
	private String source;
	@Value("${Destination}")
	private String dest;
	@Value("${NumberOfPassengers}")
	private int nop;
	@Value("${BaseFare}")
	private double basefare;
	@Value("${TaxPercentage}")
	private int tax;
	@Value("${BookingCharge}")
	private int bookCharge;
	
	
	@Autowired
	@Qualifier("bus")
	FareService fareService;
	
	public void display()
	{
		fareService.calculate();
		
		System.out.println("passenger name: "+pname);
		System.out.println("Source: "+source);
		System.out.println("Destination: "+dest);
		System.out.println("Number of passegers: "+nop);
		System.out.println("Base fare: "+basefare);
		System.out.println("Tax In Rupee: "+tax);
		System.out.println("Bokking Cgarges: "+bookCharge);
		double total=basefare*nop;
		System.out.println("Total Base Fare: "+total);
		
		System.out.println("Final Fare: "+(total+tax+bookCharge));
	}
	
}
