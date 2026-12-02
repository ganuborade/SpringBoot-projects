package day14Task1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class OrderService {
	@Autowired
	@Qualifier("ccp")
	private PaymentService paymentService;
	public void display() {
		paymentService.pay();
	}

}
