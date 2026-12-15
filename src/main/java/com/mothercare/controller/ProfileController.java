
package com.mothercare.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mothercare.dto.ProfileUpdateRequest;
import com.mothercare.entity.User;
import com.mothercare.service.UserService;

import jakarta.validation.Valid;

@Controller
public class ProfileController 
{

    private final UserService userService;

    public ProfileController(UserService userService) 
    {
        this.userService = userService;
    }

    // DISPLAY PROFILE PAGE
    @GetMapping("/profile")
    public String showProfilePage(Model model,Principal principal) 
    {

        if (principal == null) 
        {
            return "redirect:/login";
        }

        User user = userService.getUserByMobileNumber(principal.getName());

        ProfileUpdateRequest request =new ProfileUpdateRequest();

        request.setFullName(user.getFullName());
        request.setEmail(user.getEmail());
        request.setAge(user.getAge());
        request.setGender(user.getGender());
        request.setSecurityQuestion(user.getSecurityQuestion());
        prepareProfilePage(model, user, request);

        return "common/layout";
    }

    // PROCESS PROFILE UPDATE

    @PostMapping("/profile")
    public String updateProfile(@Valid @ModelAttribute("profileUpdateRequest")
					            ProfileUpdateRequest request,
					
					            BindingResult bindingResult,
					
					            Principal principal,
					            Model model,
					            RedirectAttributes redirectAttributes)
    {

        if (principal == null) 
        {
            return "redirect:/login";
        }

        User user = userService.getUserByMobileNumber(principal.getName());

        if (bindingResult.hasErrors()) 
        {
            prepareProfilePage(model, user, request);
            return "common/layout";
        }

        try {

            userService.updateUserProfile(principal.getName(),request);

            redirectAttributes.addFlashAttribute("successMessage","Your profile has been updated successfully!");

            return "redirect:/profile";

        }
        catch (IllegalArgumentException ex) 
        {

            model.addAttribute("errorMessage",ex.getMessage());

            prepareProfilePage(model, user, request);

            return "common/layout";
        }
    }

    // COMMON PAGE DATA

    private void prepareProfilePage(Model model,User user,ProfileUpdateRequest request) 
    {
    	model.addAttribute("profileUser",user);

        model.addAttribute("profileUpdateRequest",request);

        model.addAttribute("pageTitle","MotherCare - Profile Update");

        model.addAttribute("activeMenu","profile");

        model.addAttribute("contentPage","../user/profile-content.jsp");
        model.addAttribute("securityQuestionConfigured",user.getSecurityQuestion() != null && user.getSecurityAnswer() != null	);
    }
}
