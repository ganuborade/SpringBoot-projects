package day17Task2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

	@Autowired
	Payment payment;
	public void dispaly()
	{
		payment.processPayment();
	}
}
