package com.exam4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
class OrderSystem {

	@Autowired
	@Qualifier("cash")
	PaymentService paymentService;
	public void display()
	{
		paymentService.pay();
	}
}
