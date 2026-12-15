package com.mothercare.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.dto.PhysicalActivitySummary;
import com.mothercare.entity.PhysicalActivity;
import com.mothercare.entity.User;
import com.mothercare.repository.PhysicalActivityRepository;
import com.mothercare.repository.UserRepository;

@Service
public class PhysicalActivityService 
{
	  private final PhysicalActivityRepository activityRepository;
	   private final UserRepository userRepository;
	   
	   public PhysicalActivityService(PhysicalActivityRepository activityRepository, UserRepository userRepository) 
	   {
		super();
		this.activityRepository = activityRepository;
		this.userRepository = userRepository;
	   }
	   
	   
	   @Transactional
	   public void SaveActivity(Long userId, LocalDate activityDate,String activityType,
	            Integer durationMinutes, Long steps, Double distanceKm, String notes)
	   {
		   
		   User user = userRepository.findById(userId)
				   			.orElseThrow(()-> new IllegalStateException("User not Found"));
		   
		   PhysicalActivity activity = new PhysicalActivity();
		   
		   activity.setUser(user);
	        activity.setActivityDate(activityDate);
	        activity.setActivityType(activityType);
	        activity.setDurationMinutes(durationMinutes);
	        activity.setSteps(steps);
	        activity.setDistanceKm(distanceKm);
	        activity.setNotes(notes);
	        activity.setActivitySource("MANUAL");
	        
	        activityRepository.save(activity);		   
	   }
	   
	   @Transactional(readOnly = true)
	    public PhysicalActivitySummary getSummary(Long userId, String period, LocalDate referenceDate) 
	   {

	        LocalDate startDate;
	        LocalDate endDate;
	        String selectedPeriod = period.toLowerCase();
	        switch (selectedPeriod) 
	        {
	        
	            case "weekly":
	                startDate = referenceDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

	                endDate = startDate.plusDays(6);

	                break;

	            case "monthly":

	                startDate = referenceDate.withDayOfMonth(1);

	                endDate = referenceDate.with(TemporalAdjusters.lastDayOfMonth());

	                break;

	            default:

	                selectedPeriod = "daily";

	                startDate = referenceDate;
	                endDate = referenceDate;

	                break;
	        }

	        List<PhysicalActivity> activities = activityRepository
	                    .findByUser_UserIdAndActivityDateBetweenOrderByActivityDateDescCreatedAtDesc(userId,startDate,endDate);

	        long totalSteps = 0;
	        long totalMinutes = 0;
	        double totalDistance = 0;

	        Set<LocalDate> activeDates = new HashSet<>();

	        for (PhysicalActivity activity : activities) 
	        {

	            if (activity.getSteps() != null) 
	            {
	                totalSteps += activity.getSteps();
	            }

	            if (activity.getDurationMinutes() != null) 
	            {
	                totalMinutes += activity.getDurationMinutes();
	            }

	            if (activity.getDistanceKm() != null) 
	            {
	                totalDistance += activity.getDistanceKm();
	            }

	            activeDates.add(activity.getActivityDate());
	        }

	        PhysicalActivitySummary summary = new PhysicalActivitySummary();

	        summary.setPeriod(selectedPeriod);
	        summary.setStartDate(startDate);
	        summary.setEndDate(endDate);
	        summary.setTotalSteps(totalSteps);
	        summary.setTotalDurationMinutes(totalMinutes);
	        summary.setTotalDistanceKm(Math.round(totalDistance * 100.0) / 100.0);
	        summary.setActivityCount(activities.size());
	        summary.setActiveDays(activeDates.size());
	        summary.setActivities(activities);

	        return summary;
	    }
	}