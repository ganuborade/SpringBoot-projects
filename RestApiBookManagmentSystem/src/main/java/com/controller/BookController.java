package com.controller;

import java.io.UnsupportedEncodingException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Book;
import com.service.BookService;

import jakarta.mail.MessagingException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/app")
@Validated
public class BookController {

	private final BookService service;

	public BookController(BookService service) {
		
		this.service = service;
	}
	
	@PostMapping("/save")
	public ResponseEntity<String> insert(@Valid @RequestBody Book book) throws UnsupportedEncodingException, MessagingException {
	    if (book == null || book.getBookName() == null || book.getBookName().trim().isEmpty()) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Book record not added");
	    }
	    service.insert(book);
	    
	    service.dispatchMail("Application for Java Spring Boot Developer Role", 
	    		"Dear [HR Name / Hiring Team],\r\n"
	    		+ "I hope this email finds you well.\r\n"
	    		+ "I am writing to express my interest in the Java Spring Boot Developer position at [Company Name]. With hands-on experience in building REST APIs, database integration, and backend services using Java and Spring Boot, I would welcome the opportunity to contribute to your engineering team.\r\n"
	    		+ "I have attached my resume for your review. Please let me know if you need any additional information or if we can schedule a brief discussion.\r\n"
	    		+ "Thank you for your time and consideration.\r\n"
	    		+ "Best regards,\r\n"
	    		+ "[Your Name]\r\n"
	    		+ "[Your Phone Number]\r\n"
	    		+ "[LinkedIn / GitHub Link]");
	    return ResponseEntity.status(HttpStatus.CREATED).body("Book record added");
	}
	
	@PostMapping("/saveAll")
	public ResponseEntity<String> insertAll(@RequestBody List<Book> book) {
	    if (book.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Books record not added");
	    }
	    service.insertAll(book);
	    return ResponseEntity.status(HttpStatus.CREATED).body("Books record added");
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<?> get(@PathVariable("id") int id)
	{
		Book book = service.get(id);
		if(book == null )
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("book data not found");
		}
		
		return ResponseEntity.ok(book);
	}
	
	@GetMapping("/get/")
	public ResponseEntity<?> getAll()
	{
		List<Book> book = service.getAll();
		if(book.isEmpty())
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book data not found");
		}
		
		return ResponseEntity.ok(book);
	}
	
	public ResponseEntity<String> remove(int id)
	{
		Book book = service.get(id);
		if(book != null )
		{
			service.delete(id);
			return ResponseEntity.status(HttpStatus.ACCEPTED).body("Book deleted");
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book data not found");
	}
}
