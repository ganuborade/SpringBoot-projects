package com.reflection;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class CalculationTest {

	public static void main(String[] args) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		Class <?> forName=null;
		
		/*1.Load the class  */
		try {
			forName=Class.forName("com.reflection.Calculation");
		} catch (ClassNotFoundException e) {
			
			System.out.println("Class not found");
		}

		/*2. match the class name*/
		
		if(!forName.getSimpleName().equals("Calculation"))
		{
			System.out.println("Class name not found or matched");
		}
		
		/*2. check method name and parameter*/
		
		Method declearedMethod=null;
		
		try {
			declearedMethod=forName.getDeclaredMethod("add", int.class,int.class);
		} catch (NoSuchMethodException | SecurityException e) {
			
			System.out.println("Method name not found .could be name orparameter missmathed");
		}
		
		/*create object*/
		
		Object newInstance=null;
		
		try {
			newInstance=forName.getDeclaredConstructor().newInstance();
		} catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
				| NoSuchMethodException | SecurityException e) {
			
			System.out.println("Constructor parameter not matched");
		}
		
		/*
		* call the method and check the return type
		*
		*/
		
		int result1=(int)declearedMethod.invoke(newInstance, 10,20);
		int result2=(int)declearedMethod.invoke(newInstance, -10,-20);
		int result3=(int)declearedMethod.invoke(newInstance, 0,0);
		
		
		/*check return type*/
		
		if(!declearedMethod.getReturnType().equals(int.class))
		{
			System.out.println("ReturnType missmathed");
		}
		
		
		/*Test case matching*/
		
		if((result1!=30)||result2!=-30||result3!=0)
		{
			System.out.println("Test case failed");
		}
		
		
		System.out.println("Test case passed");
	}

}
