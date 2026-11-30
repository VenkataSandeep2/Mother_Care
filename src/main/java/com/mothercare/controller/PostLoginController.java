package com.mothercare.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.mothercare.entity.User;
import com.mothercare.repository.UserRepository;
@Controller
public class PostLoginController {

	private final UserRepository userRepository;

	public PostLoginController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	 @GetMapping("/post-login")
	public String redirectAfterLogin(Principal principal) {
		User user = userRepository.findByMobileNumber(principal.getName())
				.orElseThrow(() -> new IllegalStateException("Logged user not found"));

		if (!Boolean.TRUE.equals(user.getOnboardingCompleted())) {
		    return "redirect:/onboarding";
		}

		if (user.getJourneyType() == null) {
		    return "redirect:/onboarding";
		}

		return "redirect:/dashboard";
	}

}
