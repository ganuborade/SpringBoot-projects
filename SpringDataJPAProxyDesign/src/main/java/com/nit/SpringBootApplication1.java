package com.nit;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootApplication1 {

	private final ProductServiceImple productServiceImple;

	SpringBootApplication1(ProductServiceImple productServiceImple) {
		this.productServiceImple = productServiceImple;
	}

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		ApplicationContext ctx = SpringApplication.run(SpringBootApplication1.class, args);

		ProductServiceproxy bean = ctx.getBean(ProductServiceproxy.class);
		while (true) {
			System.out.println("1.To view product");
			System.out.println("2.To view details of product");
			System.out.println("3.To buy the product");
			System.out.println("4.Exit");

			int choice=sc.nextInt();
			switch (choice) {
			case 1 -> {
				bean.viewProduct(101);
			}

			case 2 -> {
				bean.viewProductDetails(101);
			}
			case 3 -> {
				bean.purchaseProduct(101);
			}
			case 4 -> {
				System.out.println("Thank you..!");
				sc.close();
				System.exit(0);
			}
			default -> {
				System.out.println("Invalid choice..");
			}

			}

		}
	}
}
