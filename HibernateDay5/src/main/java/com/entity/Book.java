package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table(name="book_data")
@Data
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name="book_id")
	private int id;
	
	@Column(name="book_title",length = 30)
	private String title;
	
	@Column(name="book_author",length = 30)
	private String author;
	
	@Column(name="book_category",length = 30)
	private String category;
}
