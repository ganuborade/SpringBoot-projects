package com.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name="book_data")
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private long id;
	
	@Column(length = 20)
	private String name;
	
	@Column(length = 20)
	private String author;
	
	@Column(length = 20)
	private String category;
	
	private double price;
	
	private boolean avilable;

	
	public Book(String name, String author, String category, double price, boolean avilable) {
		
		this.name = name;
		this.author = author;
		this.category = category;
		this.price = price;
		this.avilable = avilable;
	}


	public Book() {
		
	}
	
}
