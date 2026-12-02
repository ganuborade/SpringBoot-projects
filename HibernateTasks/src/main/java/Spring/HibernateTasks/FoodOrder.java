package Spring.HibernateTasks;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table(name="food")
@Data
public class FoodOrder {
    @Id
	private int orderId;
	private double itemPrice;
	private int itemCount;
	private long customerPhoneNo;
	private String customerMailid;
	private String resutorantName;
	private String paymentMode;
	private String deliveryAddress;
	private String orderStatus;
	private double totalAmount;
	
	public FoodOrder() {
	}
	
	
}
