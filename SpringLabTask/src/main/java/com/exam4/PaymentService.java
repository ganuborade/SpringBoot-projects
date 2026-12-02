package com.exam4;

import org.springframework.stereotype.Service;

public interface PaymentService {

	public void pay();
	
}
@Service("upi")
class Upi implements PaymentService
{

	@Override
	public void pay() {
		// TODO Auto-generated method stub
		System.out.println("UPI.pay()");
	}
	
}
@Service
class CreditCard implements PaymentService
{

	@Override
	public void pay() {
		// TODO Auto-generated method stub
		System.out.println("CRD.pay()");
	}
	
}
@Service
class Debitcard implements PaymentService
{

	@Override
	public void pay() {
		// TODO Auto-generated method stub
		System.out.println("DC.pay()");
	}
	
}
@Service("cash")
class Cash implements PaymentService
{

	@Override
	public void pay() {
		// TODO Auto-generated method stub
		System.out.println("CASH.pay()");
	}
	
}