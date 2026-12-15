package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "prod_info")
@Data
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

	@Column(name = "product_Name", length = 20)
	private String prod_name;
	@Column(name = "about", length = 50)
	private String prod_description;
	@Column(name = "price")
	private double prod_price;
	private boolean inStock;

	public Product() {

	}

	public Product(String prod_name, String prod_description, float prod_price, boolean inStock) {
		super();
		this.prod_name = prod_name;
		this.prod_description = prod_description;
		this.prod_price = prod_price;
		this.inStock = inStock;
	}

}
