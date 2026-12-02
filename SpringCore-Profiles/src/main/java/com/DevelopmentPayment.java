package com;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevelopmentPayment implements Payment {

	@Override
	public void paymentSercvice() {
		System.out.println("Payment done at testing phase");
		

	}

}
