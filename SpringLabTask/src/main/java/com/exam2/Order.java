package com.exam2;

import lombok.Data;

@Data
public class Order {

	private int orderId;
	private String orderName,productName;
	private double amt;
}
