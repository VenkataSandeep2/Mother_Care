package com.mothercare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController 
{
	@GetMapping("/")
	public  String home(Model model)
	{
		model.addAttribute("pageTitle", "MotherCare - Home");
		
		model.addAttribute("contentPage", "/WEB-INF/views/public/home-content.jsp");
		
		return "common/layout";
	}

}
