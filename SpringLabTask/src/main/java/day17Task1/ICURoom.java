package day17Task1;

import org.springframework.stereotype.Service;

@Service("icu")
public class ICURoom implements HospitalRoom{

	@Override
	public void room() {
		// TODO Auto-generated method stub
		System.out.println("ICURoom.room()");
	}
}
