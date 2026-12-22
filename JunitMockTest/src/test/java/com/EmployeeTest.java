package com;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.entity.Employee;
import com.repository.MyData;
import com.service.MyService;

public class EmployeeTest {

	@Test
	@DisplayName("returning name")
	public void shouldReturn() {
		MyData mock = mock(MyData.class);

		Employee emp = new Employee(101, "abc", 50000.0);

		when(mock.findById(101)).thenReturn(emp);

		MyService service = new MyService(mock);

		String name = service.getEmpRequirement(101);

		assertEquals("abc", name);

	}
	
	
	@Test
	@DisplayName("Not returning name")
	public void shouldNotReturn() {
		MyData mock = mock(MyData.class);

		Employee emp = new Employee(101, "abc", 50000.0);

		when(mock.findById(101)).thenReturn(emp);

		MyService service = new MyService(mock);

		String name = service.getEmpRequirement(101);

		assertNotEquals("def", name);
		
	}
}
