package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dto.Student;


@RestController
@Controller
public class MyRestController {

	
	@GetMapping("/wish") //used with @RequestBody
	public Student save(@RequestBody Student s)
	{
		System.out.println(s);
		if(s.getAge()<18&&s.getId()==101)
		{
			s.setId(102);
			s.setAge(23);
			s.setName("ganu");
		}
		return s;
	}
	
//	@GetMapping("/wish") //used with @RequestParam 
//	public Student save(@RequestParam int id,@RequestParam String name,@RequestParam  int age)
//	{
//		Student s=new Student();
//		s.setAge(age);
//		s.setId(id);
//		s.setName(name);
//		System.out.println(s);
//		
//		return s;
//	}
	
	
//	@GetMapping("/wish/{id}/{name}/{age}")//used with @PathVariable
//	@ResponseBody
//	public Student save(@PathVariable int id,@PathVariable String name,@PathVariable  int age)
//	{
//		Student s=new Student();
//		s.setAge(age);
//		s.setId(id);
//		s.setName(name);
//		System.out.println(s);
//		
//		return s;
//	}

	
//	@PostMapping("/wish")
//	public Student postMethodName(@RequestBody Student entity) {
//		System.out.println(entity);
//		
//		return entity;
//	}
	
	
}
