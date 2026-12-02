package com;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
@SpringBootApplication
public class Main {

	public static void main(String[] args) {
		
		ApplicationContext ctx=SpringApplication.run(Main.class, args);
		BankService service = ctx.getBean(BankServiceProxy.class);
		Scanner sc =new Scanner(System.in);
		
		while(true)
		{
			System.out.println();
			System.out.println("1.Check Balance");
			System.out.println("2.Deposite amaunt");
			System.out.println("3.Withdrow Amaunt");
			System.out.println("4.Exit");
			System.out.println();
			System.out.println("Enter your choice..");
			int choice=sc.nextInt();
			
			switch(choice)
			{
				case 1->
				{
					System.out.println("Balance is : "+service.checkbalance());
				}
							
				case 2->
				{
					System.out.println("Enter amaunt to deposite");
					double amaunt=sc.nextDouble();
					service.deposite(amaunt);
				}
				case 3->
				{
					System.out.println("Enter amaunt to withdrow");
					double amaunt=sc.nextDouble();
					service.withdrow(amaunt);
				}
				case 4->
				{
					System.out.println("Thank you..!");
					sc.close();
					System.exit(0);
				}
				default->
				{
					System.out.println("Invalid choice..");
				}
			}
		}

	}

}
