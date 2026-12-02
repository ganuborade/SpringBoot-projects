package com.unit;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class CalculationTest    
{
	private Calculation calculation;
	private int n1;
	private int n2;
	private int expectedResult;
	
	
	@Before
	public void setUp()
	{
		calculation=new Calculation();
		n1=10;
		n2=20;
		expectedResult=30;
	}
   
	@Test
	public void test()
	{
		int result=calculation.add(n1, n2);
		
		assertEquals(result, expectedResult);
	}
	
	@After
	public void tearDown()
	{
		n1=0;
		n2=0;
		expectedResult=0;
		calculation=null;
	}
    
}
