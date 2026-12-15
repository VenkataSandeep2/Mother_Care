
package com.mothercare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mothercare.entity.FoodProduct;

public interface FoodProductRepository
        extends JpaRepository<FoodProduct, Long> {

    List<FoodProduct> findByActiveTrueOrderByCreatedAtDesc();

    List<FoodProduct> findAllByOrderByCreatedAtDesc();

    List<FoodProduct> findByActiveTrueAndAudienceInOrderByCreatedAtDesc(List<String> audiences);

    long countByActiveTrueAndDeletedFalse();
    
    long countByDeletedFalse();
    
    List<FoodProduct>findByActiveTrueAndDeletedFalseOrderByCreatedAtDesc();
    
    List<FoodProduct>findByActiveTrueAndDeletedFalseAndAudienceInOrderByCreatedAtDesc(List<String> audiences);
}
