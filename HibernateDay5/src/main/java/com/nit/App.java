package com.nit;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.dao.OprationDao;
import com.entity.Book;

public class App 
{
    public static void main( String[] args )
    {
        Scanner sc=new Scanner(System.in);
        
        while(true)
        {
        		System.out.println("Enter 1 for insert book data");
        		System.out.println("Enter 2 for retrive data");
        		System.out.println("Enter 3 for retrive data using book id");
        		System.out.println("Enter 4 for updating book title using book id");
        		System.out.println("Enter 5 for deleting book using book id");
        		System.out.println("Enter 6 for exit");
        		
        		int choice=sc.nextInt();
        		switch(choice)
        		{
	        		case 1:
	        			Book book=null;
	        			List<Book> data=new ArrayList<Book>();
	        			System.out.println("Enter how many book data to add");
	        			int count=sc.nextInt();
	        					for(int i=1;i<=count;i++)
	        					{
	        						
	        						System.out.println("Enter "+i+" th book title");
	        						String title=sc.next();
	        						System.out.println("Enter "+i+" th book author");
	        						String author=sc.next();
	        						System.out.println("Enter "+i+" th book category");
	        						String category=sc.next();
	        						
	        						book=new Book();
	        						
	        						book.setTitle(title);
	        						book.setAuthor(author);
	        						book.setCategory(category);
	        						
	        						boolean b = data.add(book);
	        					}
	        					
	        					String isInserted=OprationDao.insertData(data);
	        					System.out.println(isInserted);
//	        					data.clear();
	        					
	        		break;
	        		case 2:
//	        			List<Book> data1=new ArrayList<Book>();
//	        			System.out.println(OprationDao.getData(data1).size());
//	        			OprationDao.getData(data1).forEach(System.out::println);
	        			
	        			List<Book> data1 = OprationDao.getData();

	        		    System.out.println("Total books: " + data1.size());
	        		    data1.forEach(System.out::println);
	        		    break;
	        			
	        		case 3:
	        			System.out.println("Enter book id to retrive record");
	        			int id=sc.nextInt();
	        			List<Book> data2 = OprationDao.getData(id);
	        		    data2.forEach(System.out::println);
	        			
		        	break;
		        	
	        		case 4:
	        			
	        			System.out.println("Enter book id");;
	        			int id1=sc.nextInt();
	        			System.out.println("Enter new Book Title");
	        			String title=sc.next();
	        			int updated=OprationDao.updateBook(id1, title);
	        			if(updated>0)
	        			{
	        				System.out.println("Book updated");
	        			}
	        			else
	        			{
	        				System.out.println("Not updated");
	        			}
		        	break;
		        	
	        		case 5:
	        			System.out.println("Enter book id");;
	        			int id2=sc.nextInt();
	        			int deleted=OprationDao.deleteBook(id2);
	        			if(deleted>0)
	        			{
	        				System.out.println("Book deleted");
	        			}
	        			else
	        			{
	        				System.out.println("Not deleted");
	        			}
	        			
		        	break;
	        		case 6:
	        			System.out.println("Thank you for using Application");
	        			System.exit(0);
		        	break;
		        	
		        	
		        	
		        	default :
		        		System.out.println("Enter correct input");
		        		break;
        		}
        }
    }
}
