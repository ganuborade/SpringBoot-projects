package day;

import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;


public class Employee {

	private String empId,eName;
	private Department dept;
	public Employee() {
		super();
	}

	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String geteName() {
		return eName;
	}
	public void seteName(String eName) {
		this.eName = eName;
	}
	public Department getDept() {
		return dept;
	}
	public void setDept(Department dept) {
		this.dept = dept;
	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", eName=" + eName + ", dept=" + dept + "]";
	}
	
}
