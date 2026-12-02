package com.SpringJdbcTask3;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		ApplicationContext context = new AnnotationConfigApplicationContext(OperationConfig.class);
		OperationDao bean = context.getBean("product", OperationDao.class);

		while(true)
		{
			System.out.println("Enter your choice..");
			int choice=sc.nextInt();
			System.out.println("1.add new Product");
			System.out.println("2.Update product price and qty using pid");
			System.out.println("3.To Delete product using pid");
			System.out.println("4.View All Products");
			System.out.println("5.Exit");
			
			switch(choice)
			{
				case 1:
				{
					ProductDelivery productDelivery=new ProductDelivery();
					productDelivery.setProductId(101);
					productDelivery.setProductName("tv");
					productDelivery.setProductShippingAddress("latur");
					productDelivery.setProductPrice(45600.43);
					productDelivery.setProductQuantity(45);
					productDelivery.setProductPlaceDate("2026-09-23");
					
					int insertProduct = bean.insertProduct(productDelivery);
					if(insertProduct>0)
					{
						System.out.println("New product inserted successfuly");
					}
					else
					{
						System.out.println("Product not inserted");
					}
				}break;
				
				case 2:
				{
					int updateProduct = bean.updateProduct(4500,5, 101);
					if (updateProduct > 0) {
						System.out.println("Product Updated successfuly");
					} else {
						System.out.println("Product not Updated");
					}
				}break;
				
				case 3:
				{
					int deleteProduct = bean.deleteProduct(1001);
					if (deleteProduct > 0) {
						System.out.println("Product deleted successfuly");
					} else {
						System.out.println("Product not Delated");
					}
				}break;
				
				case 4:
				{
					bean.getAllProducts().forEach(System.out::println);
				}break;
				
				case 5:
				{
					return;
				}
				
				default :
				{
					System.out.println("enter correct input");
				}
			}
			
		}
		
		
		
		

		

		
	}

}
