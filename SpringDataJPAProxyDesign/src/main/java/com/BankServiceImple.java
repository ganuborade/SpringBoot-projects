package com;

import org.springframework.stereotype.Component;

@Component
public class BankServiceImple implements BankService {
	
	public double balence = 1000;

	@Override
	public void deposite(double amount) {
		balence+=amount;
		System.out.println("deposit sucessfully...");
	}

	@Override
	public void withdrow(double amount) {
		balence-=amount;
		System.out.println("withdraw sucessfully...");
	}

	@Override
	public double checkbalance() {
		System.out.println("Balece fech sucessfully...");
		return balence;
	}

}
