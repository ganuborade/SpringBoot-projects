package day15Task1;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class UpiPayment implements PaymentService {

	@Override
	public void pay() {
		System.out.println("UpiPayment.pay()");
	}

}
