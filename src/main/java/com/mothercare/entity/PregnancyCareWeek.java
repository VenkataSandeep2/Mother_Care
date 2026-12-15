package com.mothercare.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "pregnancy_care_weeks",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_pregnancy_care_week",
            columnNames = "week_number"
        )
    }
)
public class PregnancyCareWeek {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "week_id")
    private Long weekId;

    @Column(name = "week_number", nullable = false, unique = true)
    private Integer weekNumber;

    @Column(name = "trimester", nullable = false)
    private Integer trimester;

    @Lob
    @Column(name = "baby_development")
    private String babyDevelopment;

    @Lob
    @Column(name = "mother_changes")
    private String motherChanges;

    @Lob
    @Column(name = "care_guidance")
    private String careGuidance;

    // General weekly food recommendations
    @Lob
    @Column(name = "recommended_foods")
    private String recommendedFoods;

    // Recommended fruits for this week
    @Lob
    @Column(name = "recommended_fruits")
    private String recommendedFruits;

    // Recommended vegetables for this week
    @Lob
    @Column(name = "recommended_vegetables")
    private String recommendedVegetables;

    // Important nutrients
    @Lob
    @Column(name = "key_nutrients")
    private String keyNutrients;

    // Food safety guidance
    @Lob
    @Column(name = "foods_to_avoid")
    private String foodsToAvoid;

    @Lob
    @Column(name = "warning_signs")
    private String warningSigns;

    @Column(name = "published", nullable = false)
    private Boolean published = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getters and Setters

    public Long getWeekId() {
        return weekId;
    }

    public void setWeekId(Long weekId) {
        this.weekId = weekId;
    }

    public Integer getWeekNumber() {
        return weekNumber;
    }

    public void setWeekNumber(Integer weekNumber) {
        this.weekNumber = weekNumber;
    }

    public Integer getTrimester() {
        return trimester;
    }

    public void setTrimester(Integer trimester) {
        this.trimester = trimester;
    }

    public String getBabyDevelopment() {
        return babyDevelopment;
    }

    public void setBabyDevelopment(String babyDevelopment) {
        this.babyDevelopment = babyDevelopment;
    }

    public String getMotherChanges() {
        return motherChanges;
    }

    public void setMotherChanges(String motherChanges) {
        this.motherChanges = motherChanges;
    }

    public String getCareGuidance() {
        return careGuidance;
    }

    public void setCareGuidance(String careGuidance) {
        this.careGuidance = careGuidance;
    }

    public String getRecommendedFoods() {
        return recommendedFoods;
    }

    public void setRecommendedFoods(String recommendedFoods) {
        this.recommendedFoods = recommendedFoods;
    }

    public String getRecommendedFruits() {
        return recommendedFruits;
    }

    public void setRecommendedFruits(String recommendedFruits) {
        this.recommendedFruits = recommendedFruits;
    }

    public String getRecommendedVegetables() {
        return recommendedVegetables;
    }

    public void setRecommendedVegetables(String recommendedVegetables) {
        this.recommendedVegetables = recommendedVegetables;
    }

    public String getKeyNutrients() {
        return keyNutrients;
    }

    public void setKeyNutrients(String keyNutrients) {
        this.keyNutrients = keyNutrients;
    }

    public String getFoodsToAvoid() {
        return foodsToAvoid;
    }

    public void setFoodsToAvoid(String foodsToAvoid) {
        this.foodsToAvoid = foodsToAvoid;
    }

    public String getWarningSigns() {
        return warningSigns;
    }

    public void setWarningSigns(String warningSigns) {
        this.warningSigns = warningSigns;
    }

    public Boolean getPublished() {
        return published;
    }

    public void setPublished(Boolean published) {
        this.published = published;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
