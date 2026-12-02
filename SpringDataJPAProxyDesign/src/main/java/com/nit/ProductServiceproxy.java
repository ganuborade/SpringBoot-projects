package com.nit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service	
public class ProductServiceproxy implements ProductService{

	String user="ram";
	
	@Autowired
	ProductServiceImple service;
	
	@Override
	public void viewProduct(int productId) {
		
		if(user.equals("sam")&&productId==101)
		{
			service.viewProduct(productId);
		}
		else
		{
			System.out.println("Access Denied invalid user");
		}
	}

	@Override
	public void viewProductDetails(int productId) {
		
		if(user.equals("sam")&&productId==101)
		{
			service.viewProductDetails(productId);
		}
		else
		{
			System.out.println("Access Denied Invalid user");
		}
	}

	@Override
	public void purchaseProduct(int productId) {
		
		if(user.equals("sam")&&productId==101)
		{
			service.purchaseProduct(productId);
		}
		else
		{
			System.out.println("Access Denied invalid user");
		}
	}

}
