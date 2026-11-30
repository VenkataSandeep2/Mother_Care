
package com.mothercare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

import com.mothercare.dto.RegistrationRequest;
import com.mothercare.service.UserService;

@Controller
public class RegisterController {

    private final UserService userService;

    // Constructor injection
    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    // Display registration page
    @GetMapping("/register")
    public String showRegistrationPage(Model model) {

        model.addAttribute(
            "pageTitle",
            "MotherCare - User Registration"
        );

        model.addAttribute(
            "contentPage",
            "../auth/register-content.jsp"
        );

        model.addAttribute(
            "registrationRequest",
            new RegistrationRequest()
        );

        return "common/layout";
    }

    // Process registration form
    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("registrationRequest")
            RegistrationRequest request,
            BindingResult bindingResult,
            Model model) {

        // Check field validation errors
        if (bindingResult.hasErrors()) {

            model.addAttribute(
                "pageTitle",
                "MotherCare - User Registration"
            );

            model.addAttribute(
                "contentPage",
                "../auth/register-content.jsp"
            );

            return "common/layout";
        }

        try {

            // Call UserService
            Long userId = userService.registerUser(request);

            // Successful registration
            return "redirect:/login?registered";

        } catch (IllegalArgumentException ex) {

            // Display business validation error
            model.addAttribute(
                "registrationError",
                ex.getMessage()
            );

            model.addAttribute(
                "pageTitle",
                "MotherCare - User Registration"
            );

            model.addAttribute(
                "contentPage",
                "../auth/register-content.jsp"
            );

            return "common/layout";
        }
    }
}
