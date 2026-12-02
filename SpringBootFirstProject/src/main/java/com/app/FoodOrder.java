package com.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FoodOrder {

	private final Restaurant restaurant;
	private final Menu menu;
	private final DeliveryPartner deliveryPartner;

	@Autowired
	public FoodOrder(Restaurant restaurant, Menu menu, DeliveryPartner deliveryPartner) {
		this.restaurant = restaurant;
		this.menu = menu;
		this.deliveryPartner = deliveryPartner;
	}

	public void processOrder() {
		restaurant.displayRestaurantDetails();
		menu.displayMenuInfo();
		deliveryPartner.displayDeliveryPartnerInfo();
		System.out.println("Your food order is successfully placed!");
	}
}
