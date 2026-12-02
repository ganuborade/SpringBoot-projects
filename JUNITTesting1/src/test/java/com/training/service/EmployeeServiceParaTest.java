package com.training.service;

import static org.junit.Assert.assertEquals;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import com.training.model.Employee;

@RunWith(Parameterized.class)
public class EmployeeServiceParaTest {

    private int empid;
    private String eName;
    private String dept;
    private double salary;
    private boolean expected; 

    EmployeeServiceImpl app = new EmployeeServiceImpl();

    
    public EmployeeServiceParaTest(int empid, String eName, String dept, double salary, boolean expected) {
        this.empid = empid;
        this.eName = eName;
        this.dept = dept;
        this.salary = salary;
        this.expected = expected;
    }

    @Parameters//(name = "{index}: Testing Employee ID={0}, Name={1}, Expected Result={4}")
    public static List<Object[]> values() {
        Object[][] arr = {
            {1, "Asha", "IT", 55000, true},
            {2, "Ravi", "Finance", 42000, true},
            {3, "", "IT", 55000, false},
            {4, "Meera", "", 48000, false},
            {5, "Dev", "IT", 0, false},
            {6, "Neha", "HR", -500, false}
        };
        return Arrays.asList(arr);
    }

    @Test
    public void isValidEmployee() throws ClassNotFoundException, SQLException 
    {
        Employee e = new Employee(empid, eName, dept, salary);
        
        boolean actualResult = app.insertOneEmployeeData(e);
        
        System.out.println("Actual result: " + actualResult);
               
        assertEquals(expected, actualResult); 
    }
}
