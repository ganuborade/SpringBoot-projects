package day12Task;

import lombok.Data;

@Data
public class Transaction {

	private int transactionId;
	private String transactionType;
	private double amount;
	
}
