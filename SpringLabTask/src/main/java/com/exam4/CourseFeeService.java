package com.exam4;

import org.springframework.stereotype.Service;

public interface CourseFeeService {

	public void calculateFee();
}

@Service("java")
class JavaCourseService implements CourseFeeService
{

	@Override
	public void calculateFee() {
		// TODO Auto-generated method stub
		System.out.println("JavaCourseService.calculateFee()");
	}
	
}

@Service("spring")
class SpringCourseService implements CourseFeeService
{

	@Override
	public void calculateFee() {
		// TODO Auto-generated method stub
		System.out.println("SpringCourseService.calculateFee()");
	}
	
}

@Service("py")
class PythonCourseService implements CourseFeeService
{

	@Override
	public void calculateFee() {
		// TODO Auto-generated method stub
		System.out.println("PythonCourseService.calculateFee()");
	}
	
}