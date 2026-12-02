package com.exam4;

import org.springframework.stereotype.Service;

public interface DeliverySystem {

	public void delivery();
}

@Service("st")
class StandardDeliveryService implements DeliverySystem
{

	@Override
	public void delivery() {
		// TODO Auto-generated method stub
		System.out.println("StandardDeliveryService.delivery()");
	}
	
}

@Service("ex")
class ExpressDeliveryService  implements DeliverySystem
{

	@Override
	public void delivery() {
		// TODO Auto-generated method stub
		System.out.println("ExpressDeliveryService.delivery()");
	}
	
}

@Service("sd")
class SameDayDeliveryService implements DeliverySystem
{

	@Override
	public void delivery() {
		// TODO Auto-generated method stub
		System.out.println("SameDayDeliveryService.delivery()");
	}
	
}