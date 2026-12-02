package day5Task;

import day3Task.Doctor;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data

public class Hospital {

	private String hospitalName;
	private Doctor doctor;
	
}
