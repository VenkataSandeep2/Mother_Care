package com.mothercare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mothercare.entity.BabyCareContent;

@Repository
public interface BabyCareContentRepository
        extends JpaRepository<BabyCareContent, Long> {

    // Retrieve all articles
    List<BabyCareContent> findAll();

    // Find article using its title
    Optional<BabyCareContent> findByTitle(String title);

    // Find article using its unique slug
    Optional<BabyCareContent> findBySlug(String slug);

    // Check whether article slug already exists
    boolean existsBySlug(String slug);

    // Retrieve articles by publication status
    List<BabyCareContent> findByStatus(String status);

    // Retrieve featured articles
    List<BabyCareContent> findByFeaturedTrue();

    // Retrieve articles belonging to a category
    List<BabyCareContent> findByCategory_CategoryId(Long categoryId);

    // Retrieve published articles in a category
    List<BabyCareContent> findByCategory_CategoryIdAndStatus(Long categoryId, String status);

    // Retrieve featured published articles
    List<BabyCareContent> findByFeaturedTrueAndStatus(String status);
}