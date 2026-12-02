package com.nit;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Answer;
import com.entity.Question;

public class App 
{
    public static void main( String[] args )
    {
        Configuration cnf=new Configuration();
        
        cnf.configure("resources/hibernate-cnf.xml");
        
        SessionFactory sessionFactory = cnf.buildSessionFactory();
        
        Session openSession = sessionFactory.openSession();
        
        Transaction beginTransaction = openSession.beginTransaction();
        
        
        Question que1=new Question();
        que1.setQuestion("what are oop pillers");
        
        Question que2=new Question();
        que2.setQuestion("what is bytecode");
        
        Question que3=new Question();
        que3.setQuestion("where the transient k/w is used");
        
        
        Answer ans1=new Answer();
        ans1.setAnswer("Transient k/w is used in serilization");
        
        Answer ans2=new Answer();
        ans2.setAnswer("inheritance,polyamorphism,encapculation,abstraction");
        
        Answer ans3=new Answer();
        ans3.setAnswer("Bytecode created when .java file exucuted");
        
        
        que1.setAnswer(ans2);
        que2.setAnswer(ans3);
        que3.setAnswer(ans1);
        
        
        openSession.persist(que1);
        openSession.persist(que2);
        openSession.persist(que3);
        openSession.persist(ans1);
        openSession.persist(ans2);
        openSession.persist(ans3);
        
        
        beginTransaction.commit();
        openSession.close();
       
//        Session openSession2 = sessionFactory.openSession();
//        
//        
//        System.out.println("Data added");
//        System.out.println("Fetch the data ");
//        
//        Question reference = openSession2.getReference(Question.class,352);
//        System.out.println(reference.getQuestion());
//        System.out.println(reference.getAnswer().getAnswer());
//        
//        openSession2.close();
    }
}
