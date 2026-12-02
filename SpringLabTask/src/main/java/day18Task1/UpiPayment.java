package day18Task1;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
@Service
@Profile("upi" )
public class UpiPayment implements PaymentService{

	@Override
	public void pay() {
		
		System.out.println("Processing payment Via Upi Gateway.");
	}
}
