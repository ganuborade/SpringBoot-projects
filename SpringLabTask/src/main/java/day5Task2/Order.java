package day5Task2;

import lombok.Data;

@Data
public class Order {
	private String orderId,productName;
	private Payment payment;
	public void display()
	{
		System.out.println("Order Id: "+orderId);
		System.out.println("Product Name: "+productName);
		payment.display();
	}
}
