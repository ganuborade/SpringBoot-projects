package day12Task;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context= new ClassPathXmlApplicationContext("day12Task/application-context.xml");
		
		BankAccount bean1 = context.getBean("bankAcc",BankAccount.class);
		
		BankAccount bean2 = context.getBean("bankAcc",BankAccount.class);
		
		bean1.setAccNumber(6479);
		bean1.setAccHolderName("ram");
		bean1.setBalance(2000);
		
		
		bean2.setAccNumber(7234);
		bean2.setAccHolderName("shyam");
		bean2.setBalance(34562);
		
		System.out.println(bean1);
		System.out.println(bean2);
		
		System.out.println(bean1.hashCode()+"  &  "+bean2.hashCode());
		System.out.println(bean1==bean2);
	
	
		Transaction bean3= context.getBean("transaction",Transaction.class);
		Transaction bean4= context.getBean("transaction",Transaction.class);
	
	
		bean3.setTransactionId(1234);
		bean3.setTransactionType("W");
		bean3.setAmount(1200.0);
		
		
		bean4.setTransactionId(55674);
		bean4.setTransactionType("C");
		bean4.setAmount(5466.0);
		
		System.out.println(bean3);
		System.out.println(bean4);
		
		
		
		System.out.println(bean3.hashCode()+"  &  "+bean4.hashCode());
		System.out.println(bean3==bean4);
	
	}

}
