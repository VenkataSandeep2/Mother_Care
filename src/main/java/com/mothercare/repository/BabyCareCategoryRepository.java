package com.mothercare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mothercare.entity.BabyCareCategory;

@Repository
public interface BabyCareCategoryRepository extends JpaRepository<BabyCareCategory, Long> {

    // Find all active categories
    List<BabyCareCategory> findByStatusTrueOrderByDisplayOrderAsc();

    // Find category using category name
    Optional<BabyCareCategory> findByCategoryName(String categoryName);

    // Find category using unique slug
    Optional<BabyCareCategory> findByCategorySlug(String categorySlug);

    // Check whether category slug already exists
    boolean existsByCategorySlug(String categorySlug);

    // Find categories by status
    List<BabyCareCategory> findByStatus(Boolean status);
}
