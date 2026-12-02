package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.connection.ConnectionProvider;
import com.entity.Book;

public class OprationDao {

	public static String insertData(List<Book> data) {
		// TODO Auto-generated method stub
		Session session = ConnectionProvider.getSession().openSession();
		Transaction transaction = session.beginTransaction();
		for(Book value:data)
		{
			session.persist(value);
		}
		
		transaction.commit();
		session.close();
		return "Data Inserted";
	}
	
	
//	public static List<Book> getData(List<Book> data) {
//		// TODO Auto-generated method stub
//		
//		Session session = ConnectionProvider.getSession().openSession();
//		Transaction transaction = session.beginTransaction();
//		List<Book> result=new ArrayList<Book>();	
//		
//		for(Book value:data)
//		{
//			result.add(session.get(Book.class, value.getId()));
//		}
//		transaction.commit();
//		session.close();
//		return result;
//	}
	public static List<Book> getData() {

	    Session session = ConnectionProvider.getSession().openSession();

	    try {
	        List<Book> result = session.createQuery("FROM Book", Book.class).getResultList();

	        return result;

	    } finally {
	        session.close();
	    }
	}

	public static List<Book> getData(int id) {

	    Session session = ConnectionProvider.getSession().openSession();

	    try {
	        List<Book> result = session
	                .createQuery("FROM Book WHERE id = :id", Book.class)
	                .setParameter("id", id)
	                .getResultList();

	        return result;

	    } finally {
	        session.close();
	    }
	}
	
	public static int updateBook(int id, String newName) {

	    Session session = ConnectionProvider.getSession().openSession();
	    Transaction tx = null;
	    int updated=0;
	    try {
	        tx = session.beginTransaction();

	        Book book = session.get(Book.class, id);

	        if (book != null) {
	            book.setTitle(newName);
	            session.merge(book);
	        }

	        updated=1;
	        tx.commit();

	    } catch (Exception e) {
	        if (tx != null) {
	            tx.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
		return updated;
	}
	
	
	public static int deleteBook(int id) {

	    Session session = ConnectionProvider.getSession().openSession();
	    Transaction tx = null;
	    int deleted=0;
	    try {
	        tx = session.beginTransaction();

	        Book book = session.get(Book.class, id);

	        if (book != null) {
	            session.remove(book);
	        }

	        tx.commit();
	        deleted=1;

	    } catch (Exception e) {
	        if (tx != null) {
	            tx.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
		return deleted;
	}
}
