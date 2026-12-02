package day11Task;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		ApplicationContext context= new ClassPathXmlApplicationContext("day11Task/application-context.xml");
		
		FoodOrder order1 = context.getBean("foodOrder",FoodOrder.class);
		
		FoodOrder order2 = context.getBean("foodOrder",FoodOrder.class);
		
		FoodOrder order3 = context.getBean("foodOrder",FoodOrder.class);
		
		System.out.println(order1.hashCode()+"  "+order2.hashCode());
		System.out.println(order1.hashCode()==order2.hashCode());//if we use scope="singleton then only one object created so hashcode will be same"
	
		order1.setFoodId(101);
		order1.setFoodName("pizaa");
		order1.setFoodItem(3);
		order1.setAmount(400.45);
		
		order2.setFoodId(102);
		order2.setFoodName("burgur");
		order2.setFoodItem(4);
		order2.setAmount(230.59);
		
		
		order3.setFoodId(103);
		order3.setFoodName("roti");
		order3.setFoodItem(6);
		order3.setAmount(30.67);
		
		System.out.println(order1);
		System.out.println(order2);
		System.out.println(order3);
	}

}
