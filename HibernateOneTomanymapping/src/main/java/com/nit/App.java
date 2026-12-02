package com.nit;

import java.util.Arrays;
import java.util.List;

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
        
        SessionFactory factory = cnf.buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();    
        
        Question que1=new Question();
        que1.setQuestion("what is java");
        
        
        Question que2=new Question();
        que2.setQuestion("what is hibernate");

        Answer ans1=new Answer();
        ans1.setAnswer("hibernate is orm freamwork");  
        ans1.setQuestion(que2);
        Answer ans2=new Answer();
        ans2.setAnswer("java is object oreinted programming language"); 
        ans2.setQuestion(que1);
        
        Answer ans3=new Answer();
        ans3.setAnswer("java is platform independent"); 
        ans3.setQuestion(que1);
        
        Answer ans4=new Answer();
        ans4.setAnswer("hibarnate follows JPA rules");
        ans4.setQuestion(que2);
        
        Answer ans5=new Answer();
        ans5.setAnswer("java supports multithreading");
        ans5.setQuestion(que1);
        
        
        List<Answer> data1=Arrays.asList(ans2,ans3,ans5);
        
        List<Answer> data2=Arrays.asList(ans1,ans4);
        
        que1.setAnswer(data1);
        que2.setAnswer(data2);
          
        
        session.persist(que1);
        session.persist(que2);
        
        session.persist(ans1);
        session.persist(ans2);
        session.persist(ans3);
        session.persist(ans4);
        session.persist(ans5);

        
        
        
        
        Question reference = session.getReference(Question.class, que2.getQueId());
        System.out.println("Question: "+reference.getQuestion());
        System.out.println("Answers: ");
        List<Answer> list = reference.getAnswer();
//        reference.getAnswer().forEach(System.out::println);//for example
        for(Answer data: list)
        {
        		System.out.println(data.getAnswer());
        }
        
        transaction.commit();
        session.close();
    }
}
