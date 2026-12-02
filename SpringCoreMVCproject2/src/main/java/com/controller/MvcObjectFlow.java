package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/object")
public class MvcObjectFlow {

	@RequestMapping("/register")
	public ModelAndView registration() {
		ModelAndView view = new ModelAndView();
		view.setViewName("register");
		return view;
	}
	
	//using direct model object (simple form)  first create model class with same fields
	
	@RequestMapping(path="/data",method = RequestMethod.POST)
	public String methodAsObj(@ModelAttribute EmployeeObject emp,Model model) {
	
		model.addAttribute("emp",emp);

		return "obj";
	}
	
	
	//using @RequestParam 
	
	/*@RequestMapping(path="/data",method = RequestMethod.POST)
	public String methodAsObj(@RequestParam String email,@RequestParam String username,@RequestParam String password,Model model) {
	
		model.addAttribute("mail", email);
		model.addAttribute("uname", username);
		model.addAttribute("pwd", password);

		

		return "obj";
	}*/
	
	
	
	/*@RequestMapping(path="/data",method = RequestMethod.POST)
	public String methodAsObj(HttpServletRequest req,Model model) {
		

		String email = req.getParameter("email");
		String uname = req.getParameter("username");
		String pwd = req.getParameter("password");

		model.addAttribute("mail", email);
		model.addAttribute("uname", uname);
		model.addAttribute("pwd", pwd);

		

		return "obj";
	}*/
	
	
	/*
	 * @RequestMapping("/request")          
	 * public ModelAndView methodAsObj(HttpServletRequest req) { 
	 * ModelAndView view = new ModelAndView();
	 * 
	 * String email = req.getParameter("email"); String uname =
	 * req.getParameter("username"); String pwd = req.getParameter("password");
	 * 
	 * view.addObject("mail", email); view.addObject("uname", uname);
	 * view.addObject("pwd", pwd);
	 * 
	 * view.setViewName("obj");
	 * 
	 * return view; }
	 */
}
