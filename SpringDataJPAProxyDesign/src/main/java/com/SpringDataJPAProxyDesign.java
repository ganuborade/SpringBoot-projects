package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDataJPAProxyDesign {

	public static void main(String[] args) {
		ApplicationContext ctx=SpringApplication.run(SpringDataJPAProxyDesign.class, args);
		
		BankServiceImple bean = ctx.getBean(BankServiceImple.class);
	
		BankServiceProxy bean2 = ctx.getBean(BankServiceProxy.class);
		IO.print( bean2.checkbalance());
	}

}
