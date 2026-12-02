package springCoreProject;

import lombok.Setter;
import lombok.ToString;

@Setter
@ToString
public class Card implements PaymenetService {

	private String cardName;
	private String cardNumber;
	
	
	@Override
	public boolean paymentVerification() {
		// TODO Auto-generated method stub
		return false;
	}

}
