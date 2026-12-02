package com;

import java.util.List;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.entity.SpaceMission;
import com.service.SpaceMissionService;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@SpringBootApplication
public class DataJpaRepositorySpaceMissionJpqlApplication {

//	private static final Logger logger = LoggerFactory.getLogger(SpaceMissionService.class);

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(DataJpaRepositorySpaceMissionJpqlApplication.class, args);

		SpaceMissionService bean = context.getBean(SpaceMissionService.class);

//		
//		SpaceMission s=new SpaceMission("SeaMission","ISRO", "India", 600000, 2027, "Working");
//	
//		SpaceMission insertData = bean.insertData(s);
//		if(insertData!=null)
//		{
//			System.out.println("Data inserted");
//		}
//		else
//		{
//			System.out.println("Something went wrong try agin");
//		}

		List<SpaceMission> byAgcyName = bean.getByAgcyName("ISRO");
		if (!byAgcyName.isEmpty()) {
			log.info("Data fetched Successfully");
			System.out.println();
			byAgcyName.forEach(System.out::println);
		} else {
			log.warn("Data not found try again later");
		}
	}

}
