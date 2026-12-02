package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class InformationController {

	@RequestMapping("/INFO")
	public String information()
	{
		return "info";
	}
}
