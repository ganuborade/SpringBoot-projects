package springCoreProject;

import org.omg.CORBA.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;


@Configuration
@PropertySources({
	@PropertySource("classspath:springCoreProject/OnlinePaymentApp.properties"),
	@PropertySource("classspath:springCoreProject/ICICI.properties"),
	@PropertySource("classspath:springCoreProject/SBI.properties")
})

@ComponentScan(basePackages="springCoreProject")
public class ShoppingConfigration {

	@Autowired
	Environment environment;
		
	@Bean
	public PhonePay phonePay()
	{
		PhonePay phonePay=new PhonePay();
		
//		phonePay.setQRCODE(environment.getProperty("phonePayQRcode"));
		return phonePay;
	}
	
	
	@Bean
	public Paytm paytm()
	{
		Paytm paytm=new Paytm();
		
		
		return paytm;
	}
	
	@Bean
	public GooglePay gPay()
	{
		GooglePay gPay=new GooglePay();
		return gPay;
	}

	
	@Bean
	public Card card()
	{
		Card card=new Card();
		return card;
	}
	
	
}
