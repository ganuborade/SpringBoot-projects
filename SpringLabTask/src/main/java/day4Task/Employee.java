package day4Task;

import lombok.Data;

@Data
public class Employee {

	private String empId,eName;
	private Department dept;
	
	public Employee() {
		super();
	}
	
//	public Employee(Department dept) {
//		super();
//		System.out.println("one args");
//		this.dept = dept;
//	}
	
//	public Employee(String empId, String eName, Department dept) {
//		super();
//		System.out.println("all args");
//		this.empId = empId;
//		this.eName = eName;
//		this.dept = dept;
//	}
	
	
}
