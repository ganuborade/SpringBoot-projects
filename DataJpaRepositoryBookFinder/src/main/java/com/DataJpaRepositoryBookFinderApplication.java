package com;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.entity.Book;
import com.repository.Bookrepository;
import com.service.BookService;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@SpringBootApplication
public class DataJpaRepositoryBookFinderApplication {

	private final Bookrepository bookrepository;

	DataJpaRepositoryBookFinderApplication(Bookrepository bookrepository) {
		this.bookrepository = bookrepository;
	}

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DataJpaRepositoryBookFinderApplication.class, args);

		BookService bean = context.getBean(BookService.class);
		Scanner sc=new Scanner(System.in);
		while(true)
		{
			System.out.println();
			System.out.println("Welcome to Book Managment System: ");
			System.out.println("1.insert 1 book record: ");
			System.out.println("2.Insert Multiple book records");
			System.out.println("3.Display all book records");
			System.out.println("4.Update book price: ");
			System.out.println("5.Fing book by id: ");
			System.out.println("6.Find by price greter: ");
			System.out.println("7.find by category first char: ");
			System.out.println("8.Desc order price");
			System.out.println("9.Exit");
			System.out.println("10.Jpql get By id: ");
			System.out.println("11.Jpql get By id and price between: ");
			System.out.println("12.Find by price between: ");
			System.out.println("13.delete by id: ");
			System.out.println();
			System.out.println("Enter your choice: ");
			
			int choice=sc.nextInt();
			switch(choice)
			{
				case 1->
				{
					System.out.println("Enter book name: ");
					sc.nextLine();
					String name=sc.nextLine();
					System.out.println("Enter book author: ");
					String author=sc.nextLine();
					System.out.println("Enter book category: ");
					String category=sc.nextLine();
					System.out.println("Enter book price: ");
					double price=sc.nextDouble();
					System.out.println("Enter book available or not: ");
					boolean available=sc.nextBoolean();
	
					
					Book b = new Book(name,author,category,price,available);

					Book insertBook = bean.insertBook(b);
					if (insertBook != null) {
						log.info("Data inserted successfully");
					}
					else
					{
						log.warn("Something went wrong try agin");
					}

				}
				case 2->
				{
					System.out.println("How many books you have to add: ");
					int n=sc.nextInt();
					List<Book> book=new ArrayList<Book>();
					for(int i=0;i<n;i++)
					{
						System.out.println("Enter book name: ");
						sc.nextLine();
						String name=sc.nextLine();
						System.out.println("Enter book author: ");
						String author=sc.nextLine();
						System.out.println("Enter book category: ");
						String category=sc.nextLine();
						System.out.println("Enter book price: ");
						double price=sc.nextDouble();
						System.out.println("Enter book available or not: ");
						boolean available=sc.nextBoolean();
		
						
						Book b = new Book(name,author,category,price,available);
						book.add(b);
						
					}
					
					List<Book> insertAll = bean.insertAll(book);
					if(!insertAll.isEmpty())
					{
						log.info("All data inserted successfully: ");
					}
					
				}
				case 3->
				{
					
					List<Book> all = bean.getAll();
					if(!all.isEmpty())
					{
						log.info("Dta fetched successfully");
						all.forEach(System.out::println);
					}
					else
					{
						log.warn("Something went wrong Data not fetched try again..?");
					}
					
				}
				case 4->
				{
					System.out.println("Enter id to update: ");
					long id=sc.nextLong();
					Book book = bean.getBook(id);
					if(book!=null)
					{
						System.out.println("Enter new price :");
						double price1=sc.nextDouble();
						book.setPrice(price1);
						Book updateBook = bean.updateBookById(id, price1);
						if(updateBook!=null)
						{
							
							log.info("here is your updated book: ");
							System.out.println(updateBook);
						}
						else
						{
							log.warn("Something went wrong: ");
						}
					}
					else
					{
						log.warn("id not matched");
					}
					
					
				}
				case 5->
				{
					System.out.println("enter id to find book: ");
					long id=sc.nextLong();
					Book book = bean.getBook(id);
					if(book!=null)
					{
						log.info("Here is your book: ");
						System.out.println(book);
					}
					else
					{
						log.warn("Something went wrong: ");
					}
				}
				case 6->
				{
					System.out.println("Enter price to find greter: ");
					double price2=sc.nextDouble();
					List<Book> byprice = bean.getByprice(price2);
					if(!byprice.isEmpty())
					{
						log.info("data fetched successfully");
						byprice.forEach(System.out::println);
					}
					else
					{
						log.warn("Something went wrong: ");
					}
				}
				case 7->
				{
					System.out.println("Enter category first char to find greter: ");
					String ch=sc.next();
					List<Book> byprice = bean.getBycategory(ch);
					if(!byprice.isEmpty())
					{
						log.info("data fetched successfully");
						byprice.forEach(System.out::println);
					}
					else
					{
						log.warn("Something went wrong: ");
					}
				}
				case 8->
				{
					
					List<Book> all = bean.getAllWithDescOrder();
					if(!all.isEmpty())
					{
						log.info("data fetched successfully");
						all.forEach(System.out::println);
					}
					else
					{
						log.warn("Something went wrong Data not fetched try again..?");
					}
				}
				case 9->
				{
					log.info("Thank you..!");
					System.exit(0);
					sc.close();
					
				}
				default ->
				{
					log.warn("Invalid input plese enter value agin...!");
				}
				
				
				
				case 10->
				{
					System.out.println("Enter id: ");
					long id=sc.nextInt();
					List<Book> jpqlgetByid = bean.jpqlgetByid(id);
					if(!jpqlgetByid.isEmpty())
					{
						log.info("data fetched successfully");
						jpqlgetByid.forEach(System.out::println);
					}
					else
					{
						log.warn("Something went wrong reEnter id: ");
					}
				}
				case 11->
				{
					System.out.println("Enter author name: ");
					sc.nextLine();
					String author=sc.nextLine();
					List<Book> at = bean.jpqlgetByIdAndPriceBetween(author);
					if(!at.isEmpty())
					{
						log.info("data fetched successfully");
						at.forEach(System.out::println);
					}
					else
					{
						log.warn("Something went wrong reEnter id: ");
					}
					
				}
				case 12->
				{
					System.out.println("Enter Strating price to find : ");
					double st=sc.nextDouble();
					System.out.println("Enter Ending price to find : ");
					double ed=sc.nextDouble();
					List<Book> between = bean.getByPriceBetween(st, ed);
				
					if(!between.isEmpty())
					{
						log.info("data fetched successfully");
						between.forEach(System.out::println);
					}
					else
					{
						log.warn("Something went wrong reEnter data: ");
					}
				
				}
				case 13->
				{
					System.out.println("Enter id :");
					long id=sc.nextLong();
					int deleteById = bean.deleteById(id);
					if(deleteById>0)
					{
						log.info("Book deleted successfully");
					}
					else
					{
						log.warn("Something went wrong try agin : ");
					}
				}
			}
			
			
			
		}
		
	}

}
