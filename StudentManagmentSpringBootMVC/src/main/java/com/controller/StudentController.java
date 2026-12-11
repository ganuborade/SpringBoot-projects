package com.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.entity.StudentData;
import com.service.StudentServiceimple;

@Controller
public class StudentController {

	private StudentServiceimple service;

	public StudentController(StudentServiceimple service) {

		this.service = service;
	}

	@RequestMapping("/")
	public String homepage(Model model) {
		model.addAttribute("msg", "Welcome to Student Management Application");
		return "index";
	}

	@RequestMapping("/insert")
	public String insertpage(Model model) {
		model.addAttribute("message", "Insert Student Details");
		return "insert";
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public String saveStudent(@RequestParam String name, @RequestParam String email, @RequestParam String course,
			Model model) {
		StudentData s = new StudentData();
		s.setName(name);
		s.setEmail(email);
		s.setCourse(course);

		service.insertStudent(s);
		model.addAttribute("message", "Student inserted successfully!");
		return "msg";
	}

	@RequestMapping("/display")
	public String displayStudents(Model model) {
		model.addAttribute("students", service.getAllStudents());
		return "display";
	}

	@RequestMapping("/search")
	public String findStudent(Model model) {
		model.addAttribute("message", "Search Student");
		return "search";
	}
	
	@RequestMapping("/searchBy")
	public String findStudentBy(Model model) {
		model.addAttribute("message", "Search Student");
		return "searchBy";
	}

	@RequestMapping(value = "/find", method = RequestMethod.GET)
	public String findStudentResult(@RequestParam long id, Model model) {
		StudentData student = service.findById(id).orElse(null);
		
		model.addAttribute("student", student);
		return "search-result";
	}
	
	@RequestMapping(value = "/findByName", method = RequestMethod.GET)
	public String findStudentByName(@RequestParam String name, Model model) {
		List<StudentData> students = service.findByName(name);
		
		model.addAttribute("students", students);
		return "searchBy-result";
	}

	@RequestMapping(value = "/findByCourse", method = RequestMethod.GET)
	public String findStudentByCourse(@RequestParam String course, Model model) {
		List<StudentData> students = service.findByCourseContaining(course);
		
		model.addAttribute("students", students);
		return "searchBy-result";
	}
	
	@RequestMapping("/edit")
    public String editStudent(@RequestParam int id,
    		       Model model) {
        StudentData student = service.findById(id)
        		                  .orElse(null);
        model.addAttribute("student", student);
        return "update";
    }
	
	@RequestMapping(value="/update",method = RequestMethod.POST)
	public String updateData(@RequestParam long id,@RequestParam String name,@RequestParam String email,@RequestParam String course,Model model)
	{
		StudentData s=new StudentData();
		s.setId(id);
		s.setCourse(course);
		s.setEmail(email);
		s.setName(name);
		service.updateStudent(s);
		model.addAttribute("message","Student data updated");
		return "msg";
	}
	
	
	 @RequestMapping("/delete")
	    public String deleteStudent(@RequestParam long id, Model model) {
	        service.deleteStudent(id);
	        model.addAttribute("message", "Student deleted successfully!");
	        return "msg";
	    }
}
