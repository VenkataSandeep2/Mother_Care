
package com.mothercare.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mothercare.service.AdminPregnancyFoodService;

@Controller
@RequestMapping("/admin/food-plans")
public class AdminPregnancyFoodController 
{
    private final AdminPregnancyFoodService foodService;

    public AdminPregnancyFoodController(AdminPregnancyFoodService foodService) 
    {
        this.foodService = foodService;
    }

    @GetMapping
    public String showFoodPlanner(
            @RequestParam(name = "week", defaultValue = "1")
            Integer week,
            @RequestParam(name = "day", defaultValue = "Monday")
            String day, Model model) 
    {
        model.addAttribute("selectedWeek", week);
        model.addAttribute("selectedDay", day);
        model.addAttribute("days", List.of("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));

        model.addAttribute("mealTypes", List.of("BREAKFAST", "FRUITS", "LUNCH", "EVENING_SNACK", "DINNER"));

        model.addAttribute("foodSchedule",foodService.getSchedule(week, day));

        model.addAttribute("pageTitle","MotherCare - Pregnancy Food Planner");

        model.addAttribute("activeMenu", "admin-food-plan");

        model.addAttribute("contentPage","/WEB-INF/views/admin/food-planner.jsp");

        return "common/layout";
    }

    @PostMapping("/save")
    public String saveFoodPlan(
            @RequestParam("week") Integer week,
            @RequestParam("day") String day,
            @RequestParam("mealType") String mealType,
            @RequestParam("mealTime") String mealTime,
            @RequestParam("option1") String option1,
            @RequestParam("option2") String option2,
            @RequestParam("option3") String option3,
            RedirectAttributes redirectAttributes) 
    {

        try {
            foodService.saveMealOptions(week, day, mealType, mealTime,
                    List.of(option1, option2, option3));

            redirectAttributes.addFlashAttribute( "successMessage", "Food options updated successfully.");
        }
        catch (IllegalArgumentException ex) 
        {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }

        redirectAttributes.addAttribute("week", week);
        redirectAttributes.addAttribute("day", day);
        return "redirect:/admin/food-plans";
    }
}
