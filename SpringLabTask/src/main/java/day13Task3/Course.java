package day13Task3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@PropertySource(value={"classpath:day13Task3/course.properties"})//without in xml <context:property-placeholder/>
public class Course {
	//without xml
	
	 @Value("${courseId}")
	    private int courseId;
	    
	    @Value("${courseName}")
	    private String courseName;
	    
	    @Value("${instructor}")
	    private String instructor;
	    
	    @Value("${durationInMonth}")
	    private int durationInMonth;
	    
	    @Value("${fees}")
	    private double fees;
	

	
}
