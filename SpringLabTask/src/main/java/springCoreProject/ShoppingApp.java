package springCoreProject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component("shoppingApp")
public class ShoppingApp {

	
	@Autowired
	@Qualifier("gPay")
	private PaymenetService paymenetService;
	
	public void payment()
	{
		paymenetService.paymentVerification();
	}
	
	
}
