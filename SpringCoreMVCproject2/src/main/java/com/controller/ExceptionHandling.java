package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/common")
public class ExceptionHandling {

	// commo for all auto executes tiltle
	@ModelAttribute
	public void commonMsg(Model model) {
		model.addAttribute("common", "Welcome to registration");

	}

	@RequestMapping("/register")
	public ModelAndView registration() {
		ModelAndView view = new ModelAndView();
		view.setViewName("register");
		return view;
	}

	@RequestMapping(path = "/data", method = RequestMethod.POST)
	public String getData(@RequestParam String email, @RequestParam String username, @RequestParam String password,
			Model model) {

		model.addAttribute("email", email);
		model.addAttribute("username", username);
		model.addAttribute("password", password);

		return "result";
	}
	
	
	@ExceptionHandler(value = NullPointerException.class)
	   public String exceptionHandlerForNumberFormat(Model model) {
		      model.addAttribute("msg", "The value is null!");
		      return "error";
	   }

}
