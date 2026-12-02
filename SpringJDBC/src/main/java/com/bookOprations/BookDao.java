package com.bookOprations;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository("book")
public class BookDao {

	//one book
	private static final String QUERY_FOR_ALLDETAILS_BYID="select bid,bname,avqnt from book where bid=?";
	//all book
	private static final String QUERY_FOR_ALLBOOKS="select bid,bname,avqnt from book";
	//insert new book
	private static final String QUERY_FOR_INSERT="insert into book(bid,bname,avqnt) values(?,?,?)";
	//delete book
	private static final String QUERY_FOR_DELETE="delete from book where bid=?";
	//update book
	private static final String QUERY_FOR_UPDATE="update book set avqnt=? where bid=?";
	
	private JdbcTemplate template;

	public BookDao(JdbcTemplate template) {
		
		this.template = template;
	}
	
	public int updateBook(int qty,int bid)
	{
		return template.update(QUERY_FOR_UPDATE,new Object[] {qty,bid});
	}
	
	public int deleteBookById(int bid)
	{
		return template.update(QUERY_FOR_DELETE,new Object[] {bid});
	}
	
	
	public int insertNewBook(BookBo book)
	{
		return template.update(QUERY_FOR_INSERT,new Object[] {
				book.getBid(),
				book.getBname(),
				book.getAvQty()
				
		});
	}
	
	
	public List<BookBo> getAllBooks()
	{
		return template.query(QUERY_FOR_ALLBOOKS, 
		(rs,row)->
		{
			BookBo book=new BookBo();
			
			book.setBid(rs.getInt(1));
			book.setBname(rs.getString(2));
			book.setAvQty(rs.getInt(3));
			
			return book;
		});
	}
	
	
	public BookBo getAllDetailsByid(int bid)
	{
		return template.queryForObject(QUERY_FOR_ALLDETAILS_BYID, new Object[] {bid},		
		(rs,row)->
		{
			BookBo book=new BookBo();
			
			book.setBid(rs.getInt(1));
			book.setBname(rs.getString(2));
			book.setAvQty(rs.getInt(3));
			
			return book;
		});
	}
}
