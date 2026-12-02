package com;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.entity.Employee;
import com.service.EmployeeService;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
public class DataJpaRepositoryEmployeeCrudApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(DataJpaRepositoryEmployeeCrudApplication.class, args);
	
		EmployeeService service = context.getBean(EmployeeService.class);
	
//		Employee emp=new Employee("pa","begluru","devoops",9834.0,2);
//		Employee employee = service.addEmployee(emp);
//		System.out.println("Employee added with id: "+emp.getId());
		
		List<Employee> all = service.getAll();
		all.forEach(System.out::println);
		
		long id=102;
		Employee e=service.getById(id);
		System.out.println(e);
		
		
		List<Employee> en=service.getByName("neha");
		en.forEach(System.out::println);
		
		
		List<Employee> em=service.getByAddress("hyd");
		em.forEach(System.out::println);
		
		List<Employee> ep=service.getByJob("java developer");
		ep.forEach(System.out::println);
	}

}
