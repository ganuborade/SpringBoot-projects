package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/spring")
public class LoginController {

	@RequestMapping("/mvcFlow")
	public ModelAndView info() {
		ModelAndView view=new ModelAndView();
		view.setViewName("info");
		return view;
	}
	
	@RequestMapping("/Part")
	public String module() {
		return "index";
	}

}
