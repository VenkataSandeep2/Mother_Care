package com.mothercare.controller;

import java.security.Principal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mothercare.entity.User;
import com.mothercare.repository.UserRepository;
@Controller
public class OnboardingController 
{
	 private final UserRepository userRepository;
	 
	 public OnboardingController(UserRepository userRepository) 
	 {
		 this.userRepository = userRepository;
	 }
	 @GetMapping("/onboarding")
	 public String showOnboarding(Model model, Principal principal)
	 {
		 
		 User user= userRepository.findByMobileNumber(principal.getName())
				 .orElseThrow(()-> new IllegalStateException("log in user not fonund"));
		 
		 
		 model.addAttribute("pageTitle", "MotherCare - Choose Your Journey");
		 model.addAttribute("contentPage", "../onboarding/onboarding-content.jsp");
		 
		 model.addAttribute("selectedJourney", user.getJourneyType());
		 
		 return "common/layout";
	 }
	 
	 @PostMapping("/onboarding")
public String saveOnboarding(@RequestParam("journeyType") String journeyType,Principal principal,RedirectAttributes redirectAttributes)
	 {
		 if (!journeyType.equals("PLANNING") && !journeyType.equals("PREGNANCY") && !journeyType.equals("BABY_CARE") && !journeyType.equals("AWARENESS")) 
		 {

			 redirectAttributes.addFlashAttribute( "onboardingError", "Please select a valid journey.");
			 
			  return "redirect:/onboarding";
		 }
		 
		 
		 User user = userRepository.findByMobileNumber(principal.getName())
	                .orElseThrow(() ->new IllegalStateException("Logged-in user not found"));

	        user.setJourneyType(journeyType);
	        user.setOnboardingCompleted(true);
	        user.setOnboardingCompletedAt(LocalDateTime.now());

	        userRepository.save(user);

	        return "redirect:/dashboard";
	 }


}
