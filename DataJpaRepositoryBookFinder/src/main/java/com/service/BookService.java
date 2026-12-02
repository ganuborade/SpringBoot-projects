package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Book;
import com.repository.Bookrepository;
@Service
public class BookService {

	@Autowired
	Bookrepository repo;
	
	public Book insertBook(Book b)
	{
		 return repo.save(b);
	}
	
	public List<Book> insertAll(List<Book> b)
	{
		return repo.saveAll(b);
	}
	
	public Book getBook(long id)
	{
		return repo.findById(id).orElse(null);
	}
	public List<Book> getAll()
	{
		return repo.findAll();
	}

	
	public Book updateBookById(long id,double price)
	{
		 Book book = repo.findById(id).orElse(null);
		 if(book!=null)
		 {
			 book.setPrice(price);
			 repo.save(book);
		 }
		 return book;
		 
	}
	
	public List<Book> getByprice(double price)
	{
		return repo.findByPriceGreaterThan(price);
	}
	
	public List<Book> getBycategory(String s)
	{
		return repo.findByCategoryStartingWithIgnoreCase(s);
	}
	
	public List<Book> getAllWithDescOrder()
	{
		return repo.findAllByOrderByPriceDesc();
	}
	
	
	//Jpql queryes
	
	public List<Book> jpqlgetByid(long id)
	{
		return repo.getById(id);
	}
	
	public List<Book> jpqlgetByIdAndPriceBetween(String author)
	{
		return repo.getByAuthorName(author);
	}
	
	
	public List<Book> getByPriceBetween(double stPrice,double edPrice)
	{
		return repo.findByPriceBetween(stPrice,edPrice);
	}
	
	
	
	//native sql type but must know table name and column name
	public int deleteById(long id)
	{
		return repo.sqlDeleteById(id);
	}
	
}
