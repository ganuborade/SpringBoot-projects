package springJdbcTasks;

import org.springframework.context.ApplicationContext;import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
//        ApplicationContext context = new ClassPathXmlApplicationContext("springJdbcTasks/application-context.xml");
    	
    		ApplicationContext context=new AnnotationConfigApplicationContext("springJdbcTasks");
        EmployeeDao employeeDao = context.getBean(EmployeeDao.class);

        
        //Employee count
        System.out.println("employee count");
        System.out.println(employeeDao.getProductCount());
        
        
        // 1. Display all records
        System.out.println("----- All Employees -----");
        List<Employee> employees = employeeDao.getAllEmployees();
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        // 2. Search and display a record using a specific ID
        System.out.println("\n----- Employee By ID -----");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter ID: ");
        int searchId = scanner.nextInt();

        try {
            Employee emp = employeeDao.getEmployeeById(searchId);
            System.out.println("Employee: " + emp.getName() + ", " + emp.getDepartment() + ", " + (int)emp.getSalary());
        } catch (Exception e) {
            System.out.println("Employee with ID " + searchId + " not found.");
        } finally {
            scanner.close();
        }
    }
}
