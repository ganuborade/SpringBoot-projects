package Spring.HibernateTasks;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
	public static void main(String[] args) {//COLUMN CUSTOMERMAILID FORMAT A25

		System.out.println("hibernate Starting");

		Configuration cnf = new Configuration();

		cnf.configure("Spring/HibernateTasks/hibernate-cnf.xml");

		SessionFactory sessionFactory = cnf.buildSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();
		
//		FoodOrder foodOrder = new FoodOrder();
//
//		foodOrder.setOrderId(102);
//		foodOrder.setItemPrice(150.0);
//		foodOrder.setItemCount(3);
//		foodOrder.setCustomerPhoneNo(76543456);
//		foodOrder.setCustomerMailid("s@gmail.com");
//		foodOrder.setDeliveryAddress("Char minar road jay hind kirana strore");
//		foodOrder.setOrderStatus("Placed");
//		foodOrder.setPaymentMode("UPI");
//		foodOrder.setResutorantName("raja pure vege");
//		foodOrder.setTotalAmount(150.0 * 3);
//
//		session.persist(foodOrder);
//		transaction.commit();
//		session.close();
//		

//		FoodOrder foodOrder2 = session.get(FoodOrder.class,102);
//		System.out.println("before updating:  "+foodOrder2);
//		foodOrder2.setItemCount(6);
//		foodOrder2.setItemPrice(300);
//		foodOrder2.setTotalAmount(foodOrder2.getItemCount()*foodOrder2.getItemPrice());
//		transaction.commit();
//		System.out.println("After updating: "+foodOrder2);
//		
		

//		Stream.of(foodOrder2).forEach(System.out::println);

		session.close();
	}
}
