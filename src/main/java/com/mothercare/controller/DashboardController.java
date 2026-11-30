
package com.mothercare.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mothercare.dto.PregnancyWeekProgress;
import com.mothercare.entity.PregnancyProfile;
import com.mothercare.entity.User;
import com.mothercare.repository.UserRepository;
import com.mothercare.repository.PregnancyProfileRepository;
import com.mothercare.service.PregnancyWeekCalculatorService;

@Controller
public class DashboardController {

    private final UserRepository userRepository;

    private final PregnancyProfileRepository pregnancyProfileRepository;

    private final PregnancyWeekCalculatorService pregnancyWeekCalculatorService;

    public DashboardController(
            UserRepository userRepository,
            PregnancyProfileRepository pregnancyProfileRepository,
            PregnancyWeekCalculatorService pregnancyWeekCalculatorService) {

        this.userRepository = userRepository;
        this.pregnancyProfileRepository = pregnancyProfileRepository;
        this.pregnancyWeekCalculatorService =
                pregnancyWeekCalculatorService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model, Principal principal) {

        // 1. Retrieve the currently logged-in user
        User user = userRepository.findByMobileNumber(principal.getName())
                .orElseThrow(() ->
                        new IllegalStateException("Logged-in user not found"));

        // 2. Verify onboarding completion
        if (!Boolean.TRUE.equals(user.getOnboardingCompleted())
                || user.getJourneyType() == null
                || user.getJourneyType().isBlank()) {

            return "redirect:/onboarding";
        }

        // 3. Add user information
        model.addAttribute("userName", user.getFullName());
        model.addAttribute("journeyType", user.getJourneyType());

        // 4. Pregnancy week calculation
        if ("PREGNANCY".equals(user.getJourneyType())) {

            List<PregnancyProfile> activeProfiles =
                    pregnancyProfileRepository
                            .findByUserAndPregnancyStatus(user, "ACTIVE");

            if (!activeProfiles.isEmpty()) {

                PregnancyProfile profile = activeProfiles.get(0);

                PregnancyWeekProgress progress =
                        pregnancyWeekCalculatorService
                                .calculateProgress(profile);

                model.addAttribute("pregnancyProgress", progress);
                model.addAttribute("hasPregnancyProfile", true);

            } else {

                model.addAttribute("hasPregnancyProfile", false);
            }
        }

        // 5. Dashboard page configuration
        model.addAttribute("pageTitle", "MotherCare - Dashboard");

        model.addAttribute(
                "contentPage",
                "../dashboard/dashboard-content.jsp");

        model.addAttribute("activeMenu", "dashboard");

        // 6. Display dashboard
        return "common/layout";
    }
}
