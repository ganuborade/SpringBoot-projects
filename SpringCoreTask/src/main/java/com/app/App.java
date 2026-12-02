package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.configration.EmployeeConfigration;
import com.service.EmployeeService;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(EmployeeConfigration.class);
        
//      Employee bean = context.getBean("employee",Employee.class);
        
        EmployeeService bean=context.getBean("employeeService",EmployeeService.class);
        
        	bean.display();
//      System.out.println(bean);
    }
}
