package com.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LogicController {

	@RequestMapping("/model")
	public String dynamicData(Model model)
	{
		model.addAttribute("name","siraj");
		model.addAttribute("id",5);
		
		List<String> list=Arrays.asList("ram","tom","jimmy","pavan");
		model.addAttribute("list",list);
		
		return "dynamic";
	}
	
	
	@RequestMapping("/modelview")
	public ModelAndView modelData()
	{
		ModelAndView mView=new ModelAndView();
		mView.addObject("name","siraj");
		mView.addObject("id",5);
		
		List<String> list=Arrays.asList("ram","tom","jimmy","pavan");
		mView.addObject("list",list);
		
		mView.setViewName("dynamic");
		
		return mView;
	}
}
