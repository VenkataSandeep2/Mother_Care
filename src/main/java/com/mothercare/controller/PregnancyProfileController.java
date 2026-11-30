
package com.mothercare.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

import com.mothercare.dto.PregnancyProfileRequest;
import com.mothercare.entity.User;
import com.mothercare.repository.UserRepository;
import com.mothercare.service.PregnancyProfileService;

@Controller
public class PregnancyProfileController {

    private final PregnancyProfileService pregnancyProfileService;
    private final UserRepository userRepository;

    public PregnancyProfileController(
            PregnancyProfileService pregnancyProfileService,
            UserRepository userRepository) {
        this.pregnancyProfileService = pregnancyProfileService;
        this.userRepository = userRepository;
    }

    @GetMapping("/pregnancy-profile")
    public String showPregnancyProfile(Model model, Principal principal) {

        User user = getLoggedInUser(principal);

        model.addAttribute("pregnancyProfileRequest",
                new PregnancyProfileRequest());

        model.addAttribute("pregnancyProfiles",
                pregnancyProfileService.getPregnancyProfiles(user));

        model.addAttribute("pageTitle", "MotherCare - Pregnancy Profile");
        model.addAttribute("contentPage",
                "../pregnancy/pregnancy-profile-content.jsp");

        return "common/layout";
    }

    @PostMapping("/pregnancy-profile")
    public String savePregnancyProfile(
            @Valid @ModelAttribute("pregnancyProfileRequest")
            PregnancyProfileRequest request,
            BindingResult bindingResult,
            Principal principal,
            RedirectAttributes redirectAttributes,
            Model model) {

        User user = getLoggedInUser(principal);

        if (bindingResult.hasErrors()) {
            model.addAttribute("pregnancyProfiles",
                    pregnancyProfileService.getPregnancyProfiles(user));
            model.addAttribute("pageTitle",
                    "MotherCare - Pregnancy Profile");
            model.addAttribute("contentPage",
                    "../pregnancy/pregnancy-profile-content.jsp");
            return "common/layout";
        }

        try {
            pregnancyProfileService.savePregnancyProfile(request, user);

            redirectAttributes.addFlashAttribute("successMessage",
                    "Pregnancy profile saved successfully!");

            return "redirect:/pregnancy-profile";

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute("errorMessage",
                    ex.getMessage());

            return "redirect:/pregnancy-profile";
        }
    }

    private User getLoggedInUser(Principal principal) {

        if (principal == null) {
            throw new IllegalStateException("User is not logged in");
        }

        return userRepository.findByMobileNumber(principal.getName())
                .orElseThrow(() ->
                        new IllegalStateException("Logged-in user not found"));
    }
}
