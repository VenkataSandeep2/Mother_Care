
package com.mothercare.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mothercare.entity.User;
import com.mothercare.entity.PregnancyProfile;
import com.mothercare.repository.UserRepository;
import com.mothercare.repository.PregnancyProfileRepository;
import com.mothercare.service.PregnancyProfileService;
import com.mothercare.service.PregnancyWeekCalculatorService;
import com.mothercare.dto.PregnancyWeekProgress;

@Controller
public class DashboardController {

    private final UserRepository userRepository;
    private final PregnancyProfileRepository pregnancyProfileRepository;
    private final PregnancyWeekCalculatorService pregnancyWeekCalculatorService;
    private final PregnancyProfileService pregnancyProfileService;

    
    
    public DashboardController(UserRepository userRepository, PregnancyProfileRepository pregnancyProfileRepository,
			PregnancyWeekCalculatorService pregnancyWeekCalculatorService,
			PregnancyProfileService pregnancyProfileService) {
		super();
		this.userRepository = userRepository;
		this.pregnancyProfileRepository = pregnancyProfileRepository;
		this.pregnancyWeekCalculatorService = pregnancyWeekCalculatorService;
		this.pregnancyProfileService = pregnancyProfileService;
	}



	@GetMapping("/dashboard")
    public String showDashboard(Model model, Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        // Get logged-in user
        User user = userRepository.findByMobileNumber(principal.getName())
                .orElseThrow(() ->
                    new IllegalStateException("Logged-in user not found"));

        model.addAttribute("userName", user.getFullName());

        model.addAttribute("journeyType", "PREGNANCY");

        model.addAttribute("hasPregnancyProfile", false);
        
        model.addAttribute("pregnancyCompleted", false);
        
        model.addAttribute("deliveryReminder", "");
        
        // Get active pregnancy profile
        List<PregnancyProfile> activeProfiles = pregnancyProfileRepository
        										.findByUserAndPregnancyStatus(user, "ACTIVE");

        if (!activeProfiles.isEmpty()) {

            PregnancyProfile profile = activeProfiles.get(0);

//            PregnancyWeekProgress progress = pregnancyWeekCalculatorService.calculateProgress(profile);

           // model.addAttribute("pregnancyProgress", progress);
            model.addAttribute("hasPregnancyProfile", true);
            

            model.addAttribute("deliveryReminder",
                pregnancyProfileService .getDeliveryReminder(profile));

            try {

                PregnancyWeekProgress progress = pregnancyWeekCalculatorService
                									.calculateProgress(profile);

                model.addAttribute( "pregnancyProgress", progress);

            } catch (IllegalArgumentException| IllegalStateException ex) 
            {

                model.addAttribute("calculationError",ex.getMessage());
            }

        }
        else 
        {

            // GET COMPLETED PREGNANCY

            pregnancyProfileService
                .getLatestDeliveredPregnancy(user)
                .ifPresent(profile -> 
                {
                	model.addAttribute( "pregnancyCompleted", true);

                    model.addAttribute("completedPregnancy", profile);

                    model.addAttribute("journeyType", "BABY_CARE");
                });
        }


        model.addAttribute("pageTitle", "MotherCare - Dashboard");

        model.addAttribute("contentPage", "/WEB-INF/views/dashboard/dashboard-content.jsp");

        model.addAttribute( "activeMenu", "dashboard");

        model.addAttribute( "showSidebar", true);

        return "common/layout";
    }
}