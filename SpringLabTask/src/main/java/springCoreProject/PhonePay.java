package springCoreProject;

import lombok.Setter;
import lombok.ToString;

@Setter
@ToString
public class PhonePay implements PaymenetService {

	
	private String QRCODE;
	private String name;
	@Override
	public boolean paymentVerification() {
		// TODO Auto-generated method stub
		return false;
	}

}
