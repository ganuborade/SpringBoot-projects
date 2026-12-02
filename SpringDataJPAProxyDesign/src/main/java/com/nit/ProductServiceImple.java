package com.nit;

import org.springframework.stereotype.Service;

@Service
public class ProductServiceImple implements ProductService{

	int productId=101;
	String productName="watch";
	double price=4500;
	
	
	
	@Override
	public void viewProduct(int productId) {
		System.out.println("product name: "+productName);
		
	}
	
	@Override
	public void viewProductDetails(int productId)
	{
		System.out.println("product id: "+productId);
		System.out.println("product name: "+productName);
		System.out.println("priec: "+price);
	}
	@Override
	public void purchaseProduct(int productId) {
		
		System.out.println("Product placed successfully..");
		System.out.println("product id: "+productId);
		System.out.println("product name: "+productName);
		System.out.println("priec: "+price);
		
	}

	
}
