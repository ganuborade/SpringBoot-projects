package com.exam4;

import org.springframework.stereotype.Service;

public interface FareService {
	public void calculate();

}

@Service("bus")
class Bus implements FareService
{

	@Override
	public void calculate() {
		// TODO Auto-generated method stub
		System.out.println("Bus.calculate()");
	}
	
}

@Service("train")
class Train implements FareService
{

	@Override
	public void calculate() {
		// TODO Auto-generated method stub
		System.out.println("Train.calculate()");
	}
	
}

@Service("air")
class Flight implements FareService
{

	@Override
	public void calculate() {
		// TODO Auto-generated method stub
		System.out.println("Flight.calculate()");
	}
	
}
