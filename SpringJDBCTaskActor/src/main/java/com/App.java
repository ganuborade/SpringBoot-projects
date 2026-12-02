package com;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ApplicationContext context = new AnnotationConfigApplicationContext("com");

		ActorDao bean = context.getBean(ActorDao.class);
		while (true) {
			
			System.out.println();
			System.out.println("1.Insert new actor data");
			System.out.println("2.Get all actor data ");
			System.out.println("3.Get actor data using id");
			System.out.println("4.Update actor salary using id");
			System.out.println("5.Update actor movie name using id");
			System.out.println("6.delete actor using id");
			System.out.println("7.exit");

			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter actor id: ");
				int id=sc.nextInt();
				System.out.println("Enter actor name: ");
				String name=sc.next();
				System.out.println("Enter actor email: ");
				String email=sc.next();
				System.out.println("Enter actor salary");
				double salary=sc.nextDouble();
				System.out.println("Enter actor movie name: ");
				String movie=sc.next();
				
				Actor actor=new Actor(id,name,email,salary,movie);
				int insertActorData = bean.insertActorData(actor);
				if(insertActorData>0)
				{
					System.out.println("Actor data added successfully");
				}
				else
				{
					System.out.println("Data not added");
				}
				break;

			case 2:
				
				break;
			case 3:
				System.out.println("Enter actor id: ");
				int aid=sc.nextInt();
				Actor actor1 = bean.getActorById(aid);
				System.out.println(actor1);
				break;

			case 4:

				break;
			case 5:

				break;

			case 6:

				break;

			case 7:
				sc.close();
				System.out.println("Than You..!");
				System.exit(0);
				break;	
			default:
				System.out.println("Invalid input");
			}
		}
		

	}
}
