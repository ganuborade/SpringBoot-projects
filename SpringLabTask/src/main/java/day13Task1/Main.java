package day13Task1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// FIX 1: Change this from com.exam to day13Task1
import day13Task1.Employee; 

public class Main {

    public static void main(String[] args) {

        
        ApplicationContext context = new AnnotationConfigApplicationContext(Employee.class);
        
        Employee bean = context.getBean("employee", Employee.class);
        Employee bean1 = context.getBean("employee", Employee.class);
        
   
        
        bean.setEid(102);
        System.out.println(bean);
        System.out.println(bean1);
        
        
        
        System.out.println(bean.hashCode());
        System.out.println(bean1.hashCode());
        
        System.out.println(bean==bean1);
    }
}
