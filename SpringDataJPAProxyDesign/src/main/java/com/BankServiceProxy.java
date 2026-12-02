package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BankServiceProxy implements BankService {
    @Autowired
	BankServiceImple serviceImple;

	
//	public BankServiceProxy(BankServiceImple serviceImple) {
//		this.serviceImple = serviceImple;
//	}

	@Override
	public void deposite(double amount) {
		if (amount <= 0) {
			System.out.println("Invalid amount...");
		}

		serviceImple.deposite(amount);

	}

	@Override
	public void withdrow(double amount) {
		if (amount <= 0 && serviceImple.balence <= amount) {
			System.out.println("Invalid amount or insuficient balence...");
		}

		serviceImple.withdrow(amount);
	}

	@Override
	public double checkbalance() {

		return serviceImple.checkbalance();
	}

}
