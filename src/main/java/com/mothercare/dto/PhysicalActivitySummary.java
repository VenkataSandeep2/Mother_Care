package com.mothercare.dto;

import java.time.LocalDate;
import java.util.List;

import com.mothercare.entity.PhysicalActivity;

public class PhysicalActivitySummary 
{
	private String period;

    private LocalDate startDate;

    private LocalDate endDate;

    private long totalSteps;

    private long totalDurationMinutes;

    private double totalDistanceKm;

    private int activityCount;

    private int activeDays;

    private List<PhysicalActivity> activities;

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public long getTotalSteps() {
		return totalSteps;
	}

	public void setTotalSteps(long totalSteps) {
		this.totalSteps = totalSteps;
	}

	public long getTotalDurationMinutes() {
		return totalDurationMinutes;
	}

	public void setTotalDurationMinutes(long totalDurationMinutes) {
		this.totalDurationMinutes = totalDurationMinutes;
	}

	public double getTotalDistanceKm() {
		return totalDistanceKm;
	}

	public void setTotalDistanceKm(double totalDistanceKm) {
		this.totalDistanceKm = totalDistanceKm;
	}

	public int getActivityCount() {
		return activityCount;
	}

	public void setActivityCount(int activityCount) {
		this.activityCount = activityCount;
	}

	public int getActiveDays() {
		return activeDays;
	}

	public void setActiveDays(int activeDays) {
		this.activeDays = activeDays;
	}

	public List<PhysicalActivity> getActivities() {
		return activities;
	}

	public void setActivities(List<PhysicalActivity> activities) {
		this.activities = activities;
	}

    

}
