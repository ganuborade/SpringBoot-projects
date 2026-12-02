package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyDataController {
	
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
