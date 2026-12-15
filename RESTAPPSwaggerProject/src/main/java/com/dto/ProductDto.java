package com.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {

	private String prod_name;

	private String prod_description;

	private double prod_price;

	private boolean inStock;

	public ProductDto() {

	}

	public ProductDto(String prod_name, String prod_description, float prod_price, boolean inStock) {
		super();
		this.prod_name = prod_name;
		this.prod_description = prod_description;
		this.prod_price = prod_price;
		this.inStock = inStock;
	}

	public ProductDto(float prod_price, boolean inStock) {
		super();
		this.prod_price = prod_price;
		this.inStock = inStock;
	}

	public ProductDto(boolean inStock) {
		super();
		this.inStock = inStock;
	}

}
