package com.dto;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Component
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {

	private String bookName;

	private String author;

	private double price;

	public BookDto(String author, double price) {

		this.author = author;
		this.price = price;
	}

	public BookDto(String bookName, String author) {

		this.bookName = bookName;
		this.author = author;
	}

	public BookDto(double price) {

		this.price = price;
	}

}
