package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/app")
public class EmployeeRegistration {

	@RequestMapping("/register")
	public ModelAndView registration() {
		ModelAndView view = new ModelAndView();
		view.setViewName("register");
		return view;
	}

	// @RequestParam
	@RequestMapping(path = "/data", method = RequestMethod.POST)
	public String getData(@RequestParam String email, @RequestParam String username, @RequestParam String password,
			Model model) {

		/*
		 * String mail=req.getParameter("email"); String
		 * uname=req.getParameter("username"); String
		 * password=req.getParameter("password");
		 */
		model.addAttribute("email", email);
		model.addAttribute("username", username);
		model.addAttribute("password", password);

		return "result";
	}

}
