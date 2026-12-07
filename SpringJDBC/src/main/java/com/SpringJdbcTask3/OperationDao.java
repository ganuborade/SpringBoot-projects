package com.SpringJdbcTask3;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository("product")
public class OperationDao {

	private static final String QUERY_FOR_ALLPRODUCTS="select p_id,p_name,SHIPPINGADD,PRICE,qty,PLACEDATE from prod";
	
	private static final String QUERY_FOR_INSERT="insert into prod values(?,?,?,?,?,?)";
	
	private static final String QUERY_FOR_UPDATE="update prod set price=? ,QTY=? where p_id=?";
	
	private static final String QUERY_FOR_DELETE="delete from prod where p_id=?";
	
	private JdbcTemplate template;

	public OperationDao(JdbcTemplate template) {
		
		this.template = template;
	}
	
	public int updateProduct(double price,int qty,int pid)
	{
		return template.update(QUERY_FOR_UPDATE,new Object[] {price,qty,pid});
	}
	public int insertProduct(ProductDelivery productDelivery)
	{
		return template.update(QUERY_FOR_INSERT,new Object[] {
			productDelivery.getProductId(),
			productDelivery.getProductName(),
			productDelivery.getProductShippingAddress(),
			productDelivery.getProductPrice(),
			productDelivery.getProductQuantity(),
			productDelivery.getProductPlaceDate()
		});
		
	}
	public List<ProductDelivery> getAllProducts()
	{
		return template.query(QUERY_FOR_ALLPRODUCTS, 
				(rs,row)->
		{
			ProductDelivery product=new ProductDelivery();
			
			product.setProductId(rs.getInt(1));
			product.setProductName(rs.getString(2));
			product.setProductShippingAddress(rs.getString(3));
			product.setProductPrice(rs.getDouble(4));
			product.setProductQuantity(rs.getInt(5));
			product.setProductPlaceDate(rs.getString(6));
			
			return product;
		});
				
		
	}

	public int deleteProduct(int pid) {
		
		return template.update(QUERY_FOR_DELETE,new Object[] {pid});
	}
}
