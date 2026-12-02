package day7Task;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("day7Task/application-context.xml");
		
		
		SmartHome bean = context.getBean("smartHome",SmartHome.class);
		
//		System.err.println(bean);
		
		
		System.out.println("Devices are:");
		bean.getDevices().stream().forEach(System.out::println);
		
		
		System.out.println("Supportive Models are:");
		bean.getSupportedModels().stream().forEach(System.out::println);
		
		System.out.println("Rooms are:");
		bean.getRooms().stream().forEach(System.out::println);
		
		System.out.println("Device Locations are:");
		bean.getDeviceLocations().forEach( (key,value)->
		System.out.println(key + "-------->" + value)
		);
		
		
	}

}
