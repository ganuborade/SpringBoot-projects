package com.jUnit;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

@RunWith(Parameterized.class)
public class CalculationTestJUnit {

	public int value1;
	public int value2;
	public int expectedResult;
	public Calculation calculation=new Calculation();
	
	
	public CalculationTestJUnit(int value1, int value2, int expectedResult) {
		
		this.value1 = value1;
		this.value2 = value2;
		this.expectedResult = expectedResult;
		
	}
	
//	@Parameters //addMethod
//	public static List<Integer []> values()
//	{
//		Integer [][] arr= {
//				{10,10,20},
//				{10,-20,-10},
//				{0,0,0},
//				{0,10,10}
//				};
//		
//		return Arrays.asList(arr);
//	}
	
	
	@Parameters  //SubMethod
	public static List<Integer []> values()
	{
		Integer [][] arr= {
				{20,10,10},
				{10,-20,30},
				{-20,-10,-10},
				{20,-10,30}
				};
		
		return Arrays.asList(arr);
	}
	
	@Test
	public void testAdd()
	{
//		int actualResult=calculation.add(value1, value2);
		
		int actualResult=calculation.sub(value1, value2); 
		assertEquals(actualResult, expectedResult);
	}
	
}
