package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.entity.Book;

import jakarta.transaction.Transactional;
@Repository
public interface Bookrepository extends JpaRepository<Book, Long> {

	
	public List<Book> findByPriceGreaterThan(double price);
	
	public List<Book> findByCategoryStartingWithIgnoreCase(String prefix);
	
	public List<Book> findByPriceGreaterThanOrderByPriceDesc(double price);
	public List<Book> findAllByOrderByPriceDesc();
	
	
	//jpql quries ////@Transactional @Modifying2 annotations for update and delete
	@Query("select b from Book b where b.id = ?1")
	public List<Book> getById(long id);
	
	@Query("select b from Book b where lower(b.author) = lower(?1)")
	public List<Book> getByAuthorName(String author);
	
	
	@Query("select b from Book b where b.price between ?1 and ?2")
	public List<Book> findByPriceBetween(double startPrice,double endPrice);

	
	//sql native query 
	 @Modifying     //this 2 annotations for update and delete
	 @Transactional
	@Query(value = "DELETE FROM book_data WHERE ID = :id", nativeQuery = true)
	public int sqlDeleteById(@Param("id") long id);
	}
