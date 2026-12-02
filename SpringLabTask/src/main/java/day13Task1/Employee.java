package day13Task1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data //for getter setter
@Component("employee") //for no need to write bean
@Scope("prototype")//for creating different objects
@PropertySource(value = { "classpath:day13Task1/employee.properties" })//for injecting values
public class Employee {

    @Value("${emp.eid}")
    private int eid;
    
    @Value("${emp.ename}")
    private String ename;
    
    @Value("${emp.dept}")
    private String dept;
    
    @Value("${emp.salary}")
    private double salary;
}
