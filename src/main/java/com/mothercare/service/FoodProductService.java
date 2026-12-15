
package com.mothercare.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.*;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.mothercare.entity.FoodProduct;
import com.mothercare.repository.FoodProductRepository;

@Service
public class FoodProductService 
{
	private final FoodProductRepository repository;

    @Value("${mothercare.upload-dir:uploads/nutrition}")
    private String uploadDirectory;

    private static final Set<String> ALLOWED_TYPES = Set.of("image/jpeg", "image/png", "image/webp");

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("jpg", "jpeg", "png", "webp");

    public FoodProductService(FoodProductRepository repository) 
    {
        this.repository = repository;
    }

    @Transactional
    public FoodProduct saveProduct(Long productId, String productName,String category,String audience, 
    		String description, String retailerName, String purchaseUrl,MultipartFile image) 
    {

        validateProduct(productName, category, audience, retailerName, purchaseUrl);

        if (description != null && description.trim().length() > 1000) {
            throw new IllegalArgumentException("Description must not exceed 1000 characters.");
        }
        FoodProduct product;

        if (productId != null) 
        {
        	product = repository.findById(productId)
                    .orElseThrow(() ->new IllegalArgumentException("Product not found."));
        }
        else 
        {
            product = new FoodProduct();
        }

        if (product.isDeleted()) throw new IllegalArgumentException("Restore the product before editing.");
        product.setProductName(productName.trim());
        product.setCategory(category.trim());
        product.setAudience(audience);
        product.setDescription(description == null ? "" : description.trim());
        product.setRetailerName(retailerName.trim());
        product.setPurchaseUrl(purchaseUrl.trim());

        if (image != null && !image.isEmpty()) 
        {
            product.setImagePath(saveImage(image));
        } 
        else if (productId == null) 
        {
            throw new IllegalArgumentException("Please upload a product image.");
        }

        if (product.getActive() == null) 
        {
            product.setActive(true);
        }

        return repository.save(product);
    }

    private void validateProduct(
					            String name,
					            String category,
					            String audience,
					            String retailer,
					            String purchaseUrl) 
    {
    	if (name == null || name.isBlank() || name.length() > 120) 
    	{
            throw new IllegalArgumentException("Enter a product name (maximum 120 characters).");
        }

        if (category == null || !Set.of("Fruits", "Vegetables", "Grains and Cereals", "Pulses and Legumes", "Dairy Products", "Nuts and Seeds", "Protein Foods", "Baby Foods", "Healthy Snacks").contains(category.trim())) 
        {
            throw new IllegalArgumentException("Select a valid product category.");
        }

        if (!Set.of("PREGNANCY", "BABY", "BOTH").contains(audience)) 
        {        	
            throw new IllegalArgumentException("Select a valid audience.");
        }

        if (retailer == null || retailer.isBlank()
                || retailer.length() > 40) {
            throw new IllegalArgumentException(
                    "Enter the retailer name.");
        }

        validatePurchaseUrl(purchaseUrl);
    }

    private void validatePurchaseUrl(String value) {

        try {
            if (value == null || value.trim().length() > 1000) throw new IllegalArgumentException();
            URI uri = URI.create(value.trim());

            if (!"https".equalsIgnoreCase(uri.getScheme())
                    || uri.getHost() == null || uri.getUserInfo() != null) {
                throw new IllegalArgumentException();
            }

        } catch (Exception ex) {
            throw new IllegalArgumentException(
                    "Enter a valid HTTPS shopping link.");
        }
    }

    private String saveImage(MultipartFile image) {

        if (image.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException(
                    "Image size must be 5 MB or less.");
        }

        String contentType = image.getContentType();

        if (contentType == null
                || !ALLOWED_TYPES.contains(contentType)) {
            throw new IllegalArgumentException(
                    "Only JPG, PNG and WEBP images are allowed.");
        }

        String originalName =
                StringUtils.cleanPath(image.getOriginalFilename());

        String extension = "";

        int dot = originalName.lastIndexOf('.');

        if (dot >= 0) {
            extension = originalName.substring(dot + 1)
                    .toLowerCase(Locale.ROOT);
        }

        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException(
                    "Invalid image extension.");
        }

        String fileName =
                UUID.randomUUID() + "." + extension;

        try {
            Path directory = Paths.get(uploadDirectory)
                    .toAbsolutePath().normalize();

            Files.createDirectories(directory);

            Path destination = directory.resolve(fileName)
                    .normalize();

            if (!destination.startsWith(directory)) {
                throw new IllegalArgumentException(
                        "Invalid image path.");
            }

            try (InputStream stream = image.getInputStream()) {
                Files.copy(stream, destination);
            }

            return "/uploads/nutrition/" + fileName;

        } catch (IOException ex) {
            throw new IllegalStateException(
                    "Unable to save the product image.", ex);
        }
    }

    @Transactional(readOnly = true)
    public java.util.List<FoodProduct> getActiveProducts() {
        return repository.findByActiveTrueAndDeletedFalseOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public java.util.List<FoodProduct> getAllProducts() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional
    public void changeProductStatus(Long id, boolean active) {

        FoodProduct product = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Product not found."));

        if (product.isDeleted()) throw new IllegalArgumentException("Restore the product first.");
        product.setActive(active);
        repository.save(product);
    }

    @Transactional
    public void deleteProduct(Long id) {
        FoodProduct product = repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Product not found."));
        if (!product.isDeleted()) {
            product.setDeleted(true);
            product.setDeletedAt(LocalDateTime.now());
            product.setActive(false);
            repository.save(product);
        }
    }

    @Transactional
    public void restoreProduct(Long id) {
        FoodProduct product = repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Product not found."));
        if (product.isDeleted()) {
            product.setDeleted(false);
            product.setDeletedAt(null);
            product.setActive(false);
            repository.save(product);
        }
    }

    public long getActiveProductCount() {
        return repository.countByActiveTrueAndDeletedFalse();
    }
}
