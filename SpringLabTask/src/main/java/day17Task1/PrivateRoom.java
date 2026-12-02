package day17Task1;

import org.springframework.stereotype.Service;

@Service("private")
public class PrivateRoom implements HospitalRoom{

	@Override
	public void room() {
		// TODO Auto-generated method stub
		System.out.println("PrivateRoom.room()");
	}
}
