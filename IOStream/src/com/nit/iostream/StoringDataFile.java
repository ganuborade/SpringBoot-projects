package com.nit.iostream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class StoringDataFile {

	
	public static void main(String[] args) throws FileNotFoundException {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Text");
		String str=sc.nextLine();
		
		System.out.println("Sending Data to file");
		try {
		FileOutputStream file=new FileOutputStream("F:\\Text Files\\nit.text");
		file.write(str.getBytes());
		
		System.out.println("file saved sucessfully...");
		file.close();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
	   try {
			System.out.println("Retrieve Data from file");

		   FileInputStream f1=new FileInputStream("F:\\Text Files\\nit.text");
	      int b;
		   while((b=f1.read())!=-1)
		   {
			   System.out.print((char)b);
		   }
		   System.out.println();
		   System.out.println("Data retrival successfully");
		   f1.close();
	   
	   }
	   catch(IOException e)
	   {
		   e.printStackTrace();
	   }
	   finally {
		sc.close();
		
	}
		
	
	}
}
