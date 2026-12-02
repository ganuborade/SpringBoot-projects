package day3Task;

import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
@Data
@RequiredArgsConstructor
public class Doctor {

	@NonNull
	private String doctorId,doctorName;
	private String spe,hospitalName;
	
	
}
