
package com.mothercare.controller;

import java.security.Principal;
import java.time.LocalDate;
import java.util.Set;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mothercare.dto.PhysicalActivitySummary;
import com.mothercare.entity.User;
import com.mothercare.repository.UserRepository;
import com.mothercare.service.PhysicalActivityService;

@Controller
public class PhysicalActivityController 
{
    private final PhysicalActivityService activityService;
    private final UserRepository userRepository;

    private static final Set<String> ALLOWED_ACTIVITIES = Set.of("Walking","Running","Other");

        public PhysicalActivityController(PhysicalActivityService activityService, UserRepository userRepository) 
        {
		super();
		this.activityService = activityService;
		this.userRepository = userRepository;
        }


	@GetMapping("/physical-activity")
    public String showPhysicalActivity(@RequestParam(defaultValue = "daily")
            			String period,
            							@RequestParam(required = false)
    									@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            			LocalDate date,
            			Principal principal,Model model) 
	{
		if (principal == null) 
		{
            return "redirect:/login";
        }

        User user = getLoggedInUser(principal);

        LocalDate selectedDate =date == null ? LocalDate.now() : date;

        if (!Set.of("daily", "weekly", "monthly") .contains(period.toLowerCase())) 
        {
            period = "daily";
        }

        PhysicalActivitySummary summary =activityService
        												.getSummary(user.getUserId(),period,selectedDate);

        model.addAttribute("userName", user.getFullName());
        model.addAttribute("summary", summary);
        model.addAttribute("selectedDate", selectedDate);
        model.addAttribute("period", period.toLowerCase());
        model.addAttribute("contentPage","/WEB-INF/views/activity/physical-activity.jsp");
        model.addAttribute("activeMenu", "physical-activity");
        model.addAttribute("showSidebar", true);
        
        return "common/layout";
    }


    // SAVE CUSTOMER ACTIVITY

    @PostMapping("/physical-activity/save")
    public String saveActivity(
				            @RequestParam
				            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
				            LocalDate activityDate,
				            @RequestParam String activityType,
				            @RequestParam Integer durationMinutes,
				            @RequestParam(required = false) Long steps,
				            @RequestParam(required = false) Double distanceKm,
				            @RequestParam(required = false) String notes,			
				            Principal principal,RedirectAttributes redirectAttributes) 
    {

        if (principal == null) 
        {
            return "redirect:/login";
        }

        User user = getLoggedInUser(principal);
        if (activityDate.isAfter(LocalDate.now())) 
        {

            redirectAttributes.addFlashAttribute("activityError", "Future activity dates cannot be recorded.");

            return "redirect:/physical-activity";
        }

        if (!ALLOWED_ACTIVITIES.contains(activityType)) 
        {
            redirectAttributes.addFlashAttribute("activityError","Please select a valid activity.");
            return "redirect:/physical-activity";
        }

        if (durationMinutes == null || durationMinutes <= 0|| durationMinutes > 1440) 
        {
            redirectAttributes.addFlashAttribute("activityError", "Enter a duration between 1 and 1440 minutes.");

            return "redirect:/physical-activity";
        }

        if (steps != null && steps < 0) 
        {

            redirectAttributes.addFlashAttribute("activityError","Steps cannot be negative.");

            return "redirect:/physical-activity";
        }

        if (distanceKm != null && (!Double.isFinite(distanceKm) || distanceKm < 0)) 
        {
            redirectAttributes.addFlashAttribute("activityError", "Enter a valid non-negative distance.");
            return "redirect:/physical-activity";
        }

        activityService.SaveActivity(user.getUserId(),activityDate,
                activityType,durationMinutes, steps, distanceKm, notes );

        redirectAttributes.addFlashAttribute("activitySuccess", "Your activity has been saved successfully.");

        return "redirect:/physical-activity?period=daily&date=" + activityDate;
    }


    // FIND CURRENTLY LOGGED-IN USER

    private User getLoggedInUser(Principal principal) 
    {

        return userRepository.findByMobileNumber(principal.getName() )
        						.orElseThrow(() -> new IllegalStateException( "Logged-in user not found"));
    }
}
