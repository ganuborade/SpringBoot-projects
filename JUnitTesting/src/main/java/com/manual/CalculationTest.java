package com.manual;

public class CalculationTest {

	public static void main(String[] args) {
		
		Calculation1 calculation1=new Calculation1();
		
		if(calculation1.add(10, 20)==30&& 
				calculation1.add(-10, -20)==-30&& 
				calculation1.add(0, 0)==0)
		{
			System.out.println("All test Case Passed");
		}
		else
		{
			System.out.println("Test case fail");
			System.out.println("class not found");
			System.out.println("Parameters not matched");
		}
	}
}
