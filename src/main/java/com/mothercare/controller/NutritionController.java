
package com.mothercare.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mothercare.service.FoodProductService;

@Controller
public class NutritionController {

    private final FoodProductService foodProductService;

    public NutritionController(
            FoodProductService foodProductService) {

        this.foodProductService = foodProductService;
    }

    @GetMapping("/nutrition")
    public String showNutritionPage(
            Model model,
            Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "foodProducts",
                foodProductService.getActiveProducts());

        model.addAttribute(
                "pageTitle",
                "MotherCare - Nutrition");

        model.addAttribute(
                "activeMenu",
                "nutrition");

        model.addAttribute(
                "contentPage",
                "../nutrition/nutrition-content.jsp");

        return "common/layout";
    }
}
