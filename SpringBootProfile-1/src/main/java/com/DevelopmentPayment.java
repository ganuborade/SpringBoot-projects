package com;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;

@Service
@ConfigurationProperties(prefix = "dev")
@ConditionalOnProperty(name = "spring.profiles.active", havingValue = "dev",matchIfMissing = true)
public class DevelopmentPayment implements Payment {

	@Override
	public void paymentSercvice() {
		System.out.println("Payment done at testing phase");
		

	}

}
