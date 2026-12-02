package com.SpringJdbcTask3;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductDelivery {

	private int productId;
	private String productName;
	private String productShippingAddress;
	private double productPrice;
	private int productQuantity;
	private String productPlaceDate;
	
	
}
