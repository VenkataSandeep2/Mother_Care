
package com.mothercare.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mothercare.entity.FoodProduct;
import com.mothercare.repository.FoodProductRepository;
import com.mothercare.service.FoodProductService;

@Controller
@RequestMapping("/admin/products")
public class AdminFoodProductController {

    private final FoodProductService productService;
    private final FoodProductRepository productRepository;

  
    public AdminFoodProductController(FoodProductService productService, FoodProductRepository productRepository) {
		super();
		this.productService = productService;
		this.productRepository = productRepository;
	}

	@GetMapping
    public String showProducts(
            @RequestParam(required = false) Long editId,
            Model model) {

        model.addAttribute("products", productService.getAllProducts());

        FoodProduct editingProduct = null;

        if (editId != null) {
            editingProduct = productRepository.findById(editId)
                    .filter(product -> !product.isDeleted())
                    .orElse(null);
        }

        model.addAttribute("editingProduct", editingProduct);

        model.addAttribute("pageTitle",
                "MotherCare - Manage Food Products");

        model.addAttribute("activeMenu", "admin-products");

        model.addAttribute("contentPage", "/WEB-INF/views/admin/product-management.jsp");

        return "common/layout";
    }

    @PostMapping("/save")
    public String saveProduct(
            @RequestParam(required = false) Long productId,
            @RequestParam String productName,
            @RequestParam String category,
            @RequestParam String audience,
            @RequestParam(required = false) String description,
            @RequestParam String retailerName,
            @RequestParam String purchaseUrl,
            @RequestParam(required = false) MultipartFile image,
            RedirectAttributes redirectAttributes) {

        try {

            productService.saveProduct(
                    productId,
                    productName,
                    category,
                    audience,
                    description,
                    retailerName,
                    purchaseUrl,
                    image
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Food product saved successfully."
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", ex.getMessage());

            return "redirect:/admin/products";
        }

        return "redirect:/admin/products";
    }

    @PostMapping("/{id}/status")
    public String changeStatus(
            @PathVariable Long id,
            @RequestParam boolean active,
            RedirectAttributes redirectAttributes) {

        try {

            productService.changeProductStatus(id, active);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    active
                            ? "Product activated."
                            : "Product hidden from customers."
            );

        } catch (IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", ex.getMessage());
        }

        return "redirect:/admin/products";
    }
    @PostMapping("/{id}/delete")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.deleteProduct(id);
            redirectAttributes.addFlashAttribute("successMessage", "Product deleted and hidden from customers.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/products";
    }

    @PostMapping("/{id}/restore")
    public String restoreProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.restoreProduct(id);
            redirectAttributes.addFlashAttribute("successMessage", "Product restored. Activate it when ready.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/products";
    }
}
