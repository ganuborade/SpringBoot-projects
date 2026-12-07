package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/task")
public class Mycontroller {

	@RequestMapping("/register")
	public ModelAndView register() {
		ModelAndView view = new ModelAndView();

		view.setViewName("register");

		return view;
	}

	@RequestMapping(path = "/data", method = RequestMethod.POST)
	public String result(@ModelAttribute StudentData s, Model model) {
		model.addAttribute("student",s);

		return "result";
	}
}
