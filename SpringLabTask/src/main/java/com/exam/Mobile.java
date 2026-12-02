package com.exam;

import lombok.Data;

@Data
public class Mobile {

	private String mobileName;
	private Battary battary;
	
	public void display()
	{
		System.out.println("battry capacity: "+battary.getBatCap());
		System.out.println("Battary type :"+battary.getBatType());
	}
}
