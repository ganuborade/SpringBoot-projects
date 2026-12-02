package com;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;

@Service
@ConfigurationProperties(prefix = "prod")
@ConditionalOnProperty(name = "spring.profiles.active", havingValue = "prod")
public class ProductionPayment implements Payment {

	@Override
	public void paymentSercvice() {
		System.out.println("Payment done at Deployment phase");

	}

}
