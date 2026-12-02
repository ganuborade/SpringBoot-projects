package day4Task2;

import lombok.Data;

@Data
public class Payment {

	private String payId,payMode;
	
	public void display()
	{
		
		System.out.println("Payment Id: "+payId);
		System.out.println("Payment Mode: "+payMode);
		System.out.println();
	}
}
