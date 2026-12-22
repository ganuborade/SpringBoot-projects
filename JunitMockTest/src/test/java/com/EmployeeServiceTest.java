package com;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import com.entity.Employee;
import com.repository.MyData;
import com.service.MyService;

public class EmployeeServiceTest {
	
	@Test
	@DisplayName("should return the name")
	public void shouldReturn() {
		// it will provide the dummy implimentation
		   MyData mock = mock(MyData.class);
		   
		   // create one expected result values
		    Employee emp=new Employee(101, "abc", 50000.0);
		    
		    // tell the mockito for what to return 
		     when(mock.findById(101)).thenReturn(emp);
		     
		    MyService service=new MyService(mock);
		    
		     String name = service.getEmpRequirement(101);
		     
		     assertEquals("abc", name);
		    
		 
	}
	
	@Test
	@DisplayName("intensionally crash")
	public void shouldCrash() {
		// it will provide the dummy implimentation
		   MyData mock = mock(MyData.class);
		   
		   // create one expected result values
		    Employee emp=new Employee(101, "abc", 50000.0);
		    
		    // tell the mockito for what to return 
		     when(mock.findById(101)).thenReturn(emp);
		     
		    MyService service=new MyService(mock);
		    
		     String name = service.getEmpRequirement(101);
		     
		     assertNotEquals("def", name);
		    
		 
	}
	
	@Test
	@DisplayName("As object not present")
	public void shouldNotFound() {
		// it will provide the dummy implimentation
		   MyData mock = mock(MyData.class);
		   
		    // tell the mockito for what to return 
		     when(mock.findById(101)).thenReturn(null);
		     
		    MyService service=new MyService(mock);
		    
		     String name = service.getEmpRequirement(101);
		     
		     assertEquals("Employee Not found!", name);
		    
		 
	}
	
	 @Nested
	    @DisplayName("Employee service test group")
	    class DivisionTests {
		 
		    

	        @Test
	        void insertSuccess() {
	        	  MyData mock = mock(MyData.class);
	        	  
	        	  Employee emp=new Employee(102, "def", 60000.0);
	        	  
	        	  when(mock.save(emp)).thenReturn(emp);
	        	  
	        	  MyService service=new MyService(mock);
	        	  
	        	  
	            assertEquals("Data inserted", service.register(emp));
	            
	            
	        }

	        @Test
	        void ByThrowsException() {
	        	 MyData mock = mock(MyData.class);
	        	  
	        	  Employee emp=null;
	        	  
	        	  when(mock.save(emp)).thenReturn(null);
	        	  
	        	  MyService service=new MyService(mock);
	        	  
	        	  
	            assertThrows(IllegalArgumentException.class,
	                    () ->  service.register(emp));
	        }
	    }


}
