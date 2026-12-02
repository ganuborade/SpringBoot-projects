package com.exam;

import lombok.Data;

@Data
public class Car {

	private String carName;
	private Engine engine;
	
	public void display()
	{
		System.out.println("Engine number: "+engine.getEngNumber());
		System.out.println("Engine Type: "+engine.getEngType());
	}
}
