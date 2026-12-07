package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.model.StudentData;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/flight")
public class FlightController {

	@ModelAttribute
	public void commonMsg(Model model) {
		model.addAttribute("common", "Welcome to registration");
		model.addAttribute("rs", "Student Details");
	}

	@RequestMapping("/register")
	public ModelAndView register()  //null pointer exception
	{
		ModelAndView view = new ModelAndView();
//		ModelAndView view = null;
		view.setViewName("register");
		return view;
	}

	
	@RequestMapping(path = "/data", method = RequestMethod.POST)
	public String result(@ModelAttribute StudentData s,  Model model) {
		
		model.addAttribute("student", s);

		return "result";
	}
	
	
	
	
	
	
//	@RequestMapping(path = "/data", method = RequestMethod.POST)
//	public String validationcheck(@Valid @ModelAttribute StudentData s, BindingResult result, Model model) {
//		if (result.hasFieldErrors()) {
//			model.addAttribute("msg", "make sure validation fullfilled");
//			return "error";
//		}
//		model.addAttribute("student", s);
//
//		return "result";
//	}
}
