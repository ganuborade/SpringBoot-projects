package day13Task2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
@Scope("prototype")
@PropertySource(value = { "classpath:day13Task2/employee.properties" })//for injecting values
public class Employee {

    @Value("${eid}")
    private int eid;
    
    @Value("${ename}")
    private String ename;
    
    @Value("${dept}")
    private String dept;
    
    @Value("${salary}")
    private double salary;
}
