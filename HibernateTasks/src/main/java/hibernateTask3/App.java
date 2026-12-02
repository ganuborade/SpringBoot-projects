package hibernateTask3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class App {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		Configuration cnf=new Configuration();
		cnf.configure("hibernateTask3/hibernate-cnf.xml");
		SessionFactory factory = cnf.buildSessionFactory();
		
		Session session = factory.openSession();
		
		Transaction transaction = session.beginTransaction();
		Employee emp=new Employee();
		
		emp.setName("jucuburg");
		emp.setFullAddress("Usa");
		emp.setCompanyName("Meta");
		emp.setHrMail("j@gmail.com");
		emp.setJoinDate(LocalDate.of(2015,8,2));
		emp.setJoinTime(LocalTime.of(13, 11));
		emp.setProjectAssignDate(LocalDateTime.of(2019, 12, 14, 12, 23));
		
		Path path=Paths.get("F:\\SpringBatch58\\weste.jpg");
		byte[] imgBytes=Files.readAllBytes(path);
		emp.setProfilePhoto(imgBytes);
		
		session.persist(emp);
		
		transaction.commit();		
		session.close();
		
		
//		Employee emp2=session.get(Employee.class, 1);
//		
//		System.out.println(emp2);
//		
//		byte[] img2=emp2.getProfilePhoto();
//		
//		Path newImgPath=Paths.get("F:\\SpringBatch58\\return.jpg");
//		Files.write(newImgPath, img2);
//		
//		System.out.println("Image is stored");
	}

}
