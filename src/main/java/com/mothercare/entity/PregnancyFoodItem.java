
package com.mothercare.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "pregnancy_food_items")
public class PregnancyFoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "food_item_id")
    private Long foodItemId;

    // Connects this food item to its selected day.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "schedule_id", nullable = false)
    private PregnancyFoodSchedule pregnancyFoodSchedule;

    // BREAKFAST, FRUITS, LUNCH, EVENING_SNACK, DINNER
    @Column(name = "meal_type", nullable = false, length = 30)
    private String mealType;

    // Example: 08:00 AM
    @Column(name = "meal_time", nullable = false, length = 30)
    private String mealTime;

    @Column(name = "food_name", nullable = false, length = 150)
    private String foodName;

    @Lob
    @Column(name = "food_description")
    private String foodDescription;

    @Lob
    @Column(name = "nutritional_benefit")
    private String nutritionalBenefit;

    @Column(name = "display_order", nullable = false)
    private Integer displayOrder = 1;

    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getFoodItemId() {
        return foodItemId;
    }

    public void setFoodItemId(Long foodItemId) {
        this.foodItemId = foodItemId;
    }

    public PregnancyFoodSchedule getPregnancyFoodSchedule() {
        return pregnancyFoodSchedule;
    }

    public void setPregnancyFoodSchedule(
            PregnancyFoodSchedule pregnancyFoodSchedule) {
        this.pregnancyFoodSchedule = pregnancyFoodSchedule;
    }

    public String getMealType() {
        return mealType;
    }

    public void setMealType(String mealType) {
        this.mealType = mealType;
    }

    public String getMealTime() {
        return mealTime;
    }

    public void setMealTime(String mealTime) {
        this.mealTime = mealTime;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getFoodDescription() {
        return foodDescription;
    }

    public void setFoodDescription(String foodDescription) {
        this.foodDescription = foodDescription;
    }

    public String getNutritionalBenefit() {
        return nutritionalBenefit;
    }

    public void setNutritionalBenefit(String nutritionalBenefit) {
        this.nutritionalBenefit = nutritionalBenefit;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
