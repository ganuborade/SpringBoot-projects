package com;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
@ConfigurationProperties(prefix = "payment")
public class Payment {

	private int paymentId;
	private String paymentEnvirnment;
	private String paymentMethod;
	private String url;
}
