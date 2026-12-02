package day17Task1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("roomService")
public class RoomAllocationService {

	
	@Autowired
	@Qualifier("private")
	HospitalRoom hospitalRoom;
	public void dispaly()
	{
		hospitalRoom.room();
	}
	
}
