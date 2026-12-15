
package com.mothercare.controller;


import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController 
{
    @GetMapping("/")
    public String home(Model model) 
    {
    	model.addAttribute("pageTitle","MotherCare - Home");

        model.addAttribute("contentPage","/WEB-INF/views/public/home-content.jsp");

        return "common/layout";
    }

    @GetMapping("/about")
    public String about(Model model ,Authentication authentication) 
    {

        model.addAttribute("pageTitle","About MotherCare");
        model.addAttribute("contentPage", "/WEB-INF/views/public/about-content.jsp");
        
        if(authentication != null && authentication.isAuthenticated() && !(authentication instanceof AnonymousAuthenticationToken))
        {
        	model.addAttribute("activeMenu", "about-us");
        }

        return "common/layout";
    }
}
