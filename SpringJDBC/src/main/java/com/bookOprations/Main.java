package com.bookOprations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new AnnotationConfigApplicationContext(BookConfigration.class);
		BookDao bean = context.getBean("book",BookDao.class);
		
		
//		int deleteBookById = bean.deleteBookById(107);
//		if(deleteBookById>0)
//			{
//				System.out.println("Book Deletd Successfully");
//			}
//			else
//			{
//				System.out.println(" Book Not Deletd");
//			}
//		
//		System.out.println("----------------------------");
		
//		BookBo book=new BookBo();
//		book.setBid(109);
//		book.setBname("data sciance");
//		book.setAvQty(6);
//		
//		int insertNewBook = bean.insertNewBook(book);
//		if(insertNewBook>0)
//		{
//			System.out.println("New Book Added Successfully");
//		}
//		else
//		{
//			System.out.println("New Book Not Added");
//		}

		
//		System.out.println("----------------------------");
//		System.out.println("get Book By Id");
//		System.out.println(bean.getAllDetailsByid(101));

		
		
//		System.out.println("----------------------------");
//		
		System.out.println("All Book Details");
		bean.getAllBooks().forEach(System.out::println);

		
		
//		System.out.println("----------------------------");
//		
//		System.out.println("Update book qty by id");
//		int updateBook = bean.updateBook(12, 102);
//		if(updateBook>0)
//		{
//			System.out.println("Book quantity updated");
//		}
//		else
//		{
//			System.out.println("Book not updated");
//		}
		
		
	}

}
