package day15Task1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class FoodOrder {

	@Autowired
	@Qualifier("creditCardPayment")
	private PaymentService paymentService;
	public void display()
	{
		paymentService.pay();
	}
}
