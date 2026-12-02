package day18Task1;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
@Service
@Profile("card")
public class CardPayment implements PaymentService{

	@Override
	public void pay()
	{
		System.out.println("payment done using card");
	}
	
}
