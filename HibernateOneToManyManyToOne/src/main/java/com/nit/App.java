package com.nit;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Department;
import com.entity.Doctor;

public class App 
{
    public static void main( String[] args )
    {
        Configuration cnf=new Configuration();
        cnf.configure("resources/hibernate-cnf.xml");
        
        SessionFactory factory = cnf.buildSessionFactory();
        
        Department dept1=new Department();
        dept1.setDeptName("Cardiologist");
        dept1.setLocation("Hyderabad");
        dept1.setEstabliedYear(1999);
        

        Doctor doctor1=new Doctor();
        doctor1.setDoctorName("Dr. Amit Sharma");
        doctor1.setSpecialization(" Cardiologist");
        doctor1.setSalary(90000.0);
        doctor1.setDepartment(dept1);
        
        Doctor doctor2=new Doctor();
        doctor2.setDoctorName("Dr. Neha Verma");
        doctor2.setSpecialization(" Cardiologist");
        doctor2.setSalary(85000.0);
        doctor2.setDepartment(dept1);

        Doctor  doctor3=new Doctor();
        doctor3.setDoctorName("Dr. Rahul Kumar");
        doctor3.setSpecialization(" Cardiologist");
        doctor3.setSalary(80000.0);
        doctor3.setDepartment(dept1);
        
        
        List<Doctor> data=Arrays.asList(doctor2,doctor3,doctor1);
        
        dept1.setDoctor(data);
        
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();
        session.persist(dept1);
   
        session.persist(doctor1);
        session.persist(doctor2);
        session.persist(doctor3);
       
        transaction.commit();
        session.close();
    }
}
