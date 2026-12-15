
package com.mothercare.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "pregnancy_food_schedules",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_week_day_schedule",
            columnNames = {"week_id", "day_of_week"}
        )
    }
)
public class PregnancyFoodSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long scheduleId;

    // Connects this day to an existing pregnancy week.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "week_id", nullable = false)
    private PregnancyCareWeek pregnancyCareWeek;

    @Column(name = "day_of_week", nullable = false, length = 15)
    private String dayOfWeek;

    @Column(name = "day_description", length = 500)
    private String dayDescription;

    @OneToMany(
        mappedBy = "pregnancyFoodSchedule",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    @OrderBy("displayOrder ASC, foodItemId ASC")
    private List<PregnancyFoodItem> foodItems = new ArrayList<>();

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

    // Add a food item and maintain both sides of the relationship.
    public void addFoodItem(PregnancyFoodItem foodItem) {
        foodItems.add(foodItem);
        foodItem.setPregnancyFoodSchedule(this);
    }

    public void removeFoodItem(PregnancyFoodItem foodItem) {
        foodItems.remove(foodItem);
        foodItem.setPregnancyFoodSchedule(null);
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }

    public PregnancyCareWeek getPregnancyCareWeek() {
        return pregnancyCareWeek;
    }

    public void setPregnancyCareWeek(PregnancyCareWeek pregnancyCareWeek) {
        this.pregnancyCareWeek = pregnancyCareWeek;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public String getDayDescription() {
        return dayDescription;
    }

    public void setDayDescription(String dayDescription) {
        this.dayDescription = dayDescription;
    }

    public List<PregnancyFoodItem> getFoodItems() {
        return foodItems;
    }

    public void setFoodItems(List<PregnancyFoodItem> foodItems) {
        this.foodItems = foodItems;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
