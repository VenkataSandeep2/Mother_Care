
package com.mothercare.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "pregnancy_profiles")

public class PregnancyProfile 
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pregnancy_id")
    private Long pregnancyId;

    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    
    @Column(name = "lmp_date")
    private LocalDate lmpDate;

    @Column(name = "expected_due_date")
    private LocalDate expectedDueDate;

    @Column(name = "due_date_source", nullable = false, length = 20)
    private String dueDateSource = "LMP";

    @Column(name = "pregnancy_status",nullable = false, length = 20)
    private String pregnancyStatus = "ACTIVE";
 // Actual delivery date

    @Column(name = "actual_delivery_date")
    private LocalDate actualDeliveryDate;


    // Pregnancy outcome

    @Column(name = "pregnancy_outcome", length = 30)
    private String pregnancyOutcome;


    // Pregnancy completion timestamp

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    
    @Column(name = "created_at",nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() 
    	{
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    	}

    @PreUpdate
    protected void onUpdate() 
    	{
        updatedAt = LocalDateTime.now();
    	}

    public Long getPregnancyId() {
        return pregnancyId;
    }

    public void setPregnancyId(Long pregnancyId) {
        this.pregnancyId = pregnancyId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getLmpDate() {
        return lmpDate;
    }

    public void setLmpDate(LocalDate lmpDate) {
        this.lmpDate = lmpDate;
    }

    public LocalDate getExpectedDueDate() {
        return expectedDueDate;
    }

    public void setExpectedDueDate(LocalDate expectedDueDate) {
        this.expectedDueDate = expectedDueDate;
    }

    public String getDueDateSource() {
        return dueDateSource;
    }

    public void setDueDateSource(String dueDateSource) {
        this.dueDateSource = dueDateSource;
    }

    public String getPregnancyStatus() {
        return pregnancyStatus;
    }

    public void setPregnancyStatus(String pregnancyStatus) {
        this.pregnancyStatus = pregnancyStatus;
    }

    
    
    public LocalDate getActualDeliveryDate() {
		return actualDeliveryDate;
	}

	public void setActualDeliveryDate(LocalDate actualDeliveryDate) {
		this.actualDeliveryDate = actualDeliveryDate;
	}

	public String getPregnancyOutcome() {
		return pregnancyOutcome;
	}

	public void setPregnancyOutcome(String pregnancyOutcome) {
		this.pregnancyOutcome = pregnancyOutcome;
	}

	public LocalDateTime getCompletedAt() {
		return completedAt;
	}

	public void setCompletedAt(LocalDateTime completedAt) {
		this.completedAt = completedAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
