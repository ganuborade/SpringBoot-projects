package com;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class ProductionPayment implements Payment {

	@Override
	public void paymentSercvice() {
		System.out.println("Payment done at Deployment phase");

	}

}
