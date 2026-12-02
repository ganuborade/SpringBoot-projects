package springCoreProject;

import lombok.Setter;
import lombok.ToString;

@Setter
@ToString
public class GooglePay implements PaymenetService {

	private String QRCODE;
	private String name;
	
	@Override
	public boolean paymentVerification() {
		
		return false;
	}

}
