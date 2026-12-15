package com.mothercare.controller;

import java.util.Locale;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mothercare.service.AdminDashboardService;

@Controller
public class AdminController {

    private final AdminDashboardService adminService;

    public AdminController( AdminDashboardService adminService) 
    {
    	this.adminService = adminService;
    }

    @GetMapping({ "/admin", "/admin/dashboard"})
    public String showAdminDashboard(

            @RequestParam( defaultValue = "ALL")
            String status,

            @RequestParam( defaultValue = "")
            String keyword,

            Model model) 
    {
    	status = status.toUpperCase(Locale.ROOT);

        if (!"ACTIVE".equals(status) && !"INACTIVE".equals(status)) 
        {
        	status = "ALL";
        }

        model.addAttribute(   "totalCustomers",
                adminService.getTotalCustomers());

        model.addAttribute("activeCustomers", adminService.getActiveCustomers());

        model.addAttribute( "inactiveCustomers", adminService.getInactiveCustomers());

        model.addAttribute( "totalProducts", adminService.getTotalProducts());

        model.addAttribute( "activeProducts", adminService.getActiveProducts());

        model.addAttribute("customers", adminService.getCustomers(status, keyword));

        model.addAttribute( "selectedStatus", status);

        model.addAttribute( "keyword", keyword);

        model.addAttribute( "pageTitle", "MotherCare - Admin Dashboard");

        model.addAttribute( "activeMenu", "admin");

        model.addAttribute("contentPage","/WEB-INF/views/admin/admin-dashboard.jsp");

        return "common/layout";
    }
}