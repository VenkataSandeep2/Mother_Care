package com.mothercare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String showLoginPage(
            Model model,
            @RequestParam(required = false) String registered,
            @RequestParam(required = false) String error,
            @RequestParam(required = false) String logout) {

        model.addAttribute("pageTitle", "MotherCare - Login");

        model.addAttribute(
                "contentPage",
                "/WEB-INF/views/auth/login-content.jsp"
        );

        if (registered != null) {
            model.addAttribute(
                    "successMessage",
                    "Registration successful. Please sign in."
            );
        }

        if (error != null) {
            model.addAttribute(
                    "loginError",
                    "Invalid mobile number or password."
            );
        }

        if (logout != null) {
            model.addAttribute(
                    "successMessage",
                    "You have successfully logged out."
            );
        }

        return "common/layout";
    }
}