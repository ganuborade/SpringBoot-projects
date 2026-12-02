package day17Task1;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("genral")
@Primary
public class GeneralWard implements HospitalRoom{

	@Override
	public void room() {
		// TODO Auto-generated method stub
		System.out.println("GeneralWard.room()");
	}

}
