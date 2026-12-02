package HibernateDay6;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import org.h2.tools.Server;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Address;
import com.entity.Patient;

public class App 
{
    public static void main( String[] args ) throws SQLException
    {
    	
    	
    	Server webserver=Server.createWebServer(
    				"-web","-webPort","8083").start();
    	
        Configuration cnf=new Configuration();
        		cnf.configure("resources/hibernate-cnf.xml");
        		SessionFactory sessionFactory = cnf.buildSessionFactory();
        		
        		Session session = sessionFactory.openSession();
        		Transaction transaction = session.beginTransaction();
        		
        		Address address=new Address();
        		address.setStreet("HiTech");
        		address.setCity("Hyd");
        		address.setState("TG");
        		address.setPinCode(500016);
        		
        		Patient p=new Patient();
        		p.setFullName("sam");
        		p.setEmail("s@gmail.com");
        		p.setPhone(76456);
        		p.setAddress(address);
        		
        		session.persist(p);
        		transaction.commit();
        		
        		session.close();
        		
        		Session session2 = sessionFactory.openSession();
        		
        		List<Patient> resultList = session2.createQuery("FROM Patient",Patient.class).getResultList();
        		
        		
        		session.close();
        		if(resultList!=null)
        		{
        			resultList.forEach(System.out::println);
        		}
    }
}
