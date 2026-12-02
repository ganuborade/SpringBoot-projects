package day10Task1;

import java.util.Map;

public class Company {

	private Map<String,Employee> employees;

	public Map<String, Employee> getEmployees() {
		return employees;
	}

	public void setEmployees(Map<String, Employee> employees) {
		this.employees = employees;
	}
	
	public void display()
	{
		System.out.println("--------employee list-------");
		for (Map.Entry<String, Employee> entry : employees.entrySet()) {
            System.out.println("Location: " + entry.getKey() + " -> " + entry.getValue());
        }
	}
//	private Set<Employee> employees;
//
//	
//	public Set<Employee> getEmployees() {
//		return employees;
//	}
//
//
//	public void setEmployees(Set<Employee> employees) {
//		this.employees = employees;
//	}


//	public void display()
//	{
//		System.out.println("Employees List");
//		for(Employee emp:employees)
//		{
//			System.out.println(emp);
//		}
//	}
	
}
