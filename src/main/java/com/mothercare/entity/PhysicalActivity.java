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
import jakarta.persistence.Table;

@Entity
@Table(name ="physical_activities")
public class PhysicalActivity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "activity_id")
	private long activityId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id",nullable = false)
	private User user;
	
	@Column(name = "activity_date",nullable = false)
	private LocalDate activityDate;
	
	@Column(name = "activity_type",nullable = false, length = 50)
	private String activityType;
	
    @Column(name = "duration_minutes", nullable = false)
	private Integer durationMinutes;
	
    @Column(name = "steps")
	private Long steps;
	
    @Column(name = "distance_km")
	private Double distanceKm;
	
    @Column(name = "notes", length = 500)
	private String notes;
	
    @Column(name = "activity_source", length = 30)
	private String activitySource;
	
    @Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;
	
	@PrePersist
	public void beforeSave()
	{
		 if (createdAt == null) 
		 {
			 createdAt = LocalDateTime.now();
		 }

	     if (activitySource == null) 
	     {
	    	 activitySource = "MANUAL";
	     }
	}


	public long getActivityId() {
		return activityId;
	}


	public void setActivityId(long activityId) {
		this.activityId = activityId;
	}


	public User getUser() {
		return user;
	}


	public void setUser(User user) {
		this.user = user;
	}


	public LocalDate getActivityDate() {
		return activityDate;
	}


	public void setActivityDate(LocalDate activityDate) {
		this.activityDate = activityDate;
	}


	public String getActivityType() {
		return activityType;
	}


	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}


	public Integer getDurationMinutes() {
		return durationMinutes;
	}


	public void setDurationMinutes(Integer durationMinutes) {
		this.durationMinutes = durationMinutes;
	}


	public Long getSteps() {
		return steps;
	}


	public void setSteps(Long steps) {
		this.steps = steps;
	}


	public Double getDistanceKm() {
		return distanceKm;
	}


	public void setDistanceKm(Double distanceKm) {
		this.distanceKm = distanceKm;
	}


	public String getNotes() {
		return notes;
	}


	public void setNotes(String notes) {
		this.notes = notes;
	}


	public String getActivitySource() {
		return activitySource;
	}


	public void setActivitySource(String activitySource) {
		this.activitySource = activitySource;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
	
	
}
