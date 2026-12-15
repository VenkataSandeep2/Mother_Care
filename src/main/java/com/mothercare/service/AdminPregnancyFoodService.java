package com.mothercare.service;

import java.util.List;

import java.util.Objects;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.entity.PregnancyCareWeek;
import com.mothercare.entity.PregnancyFoodItem;
import com.mothercare.entity.PregnancyFoodSchedule;
import com.mothercare.repository.PregnancyCareWeekRepository;
import com.mothercare.repository.PregnancyFoodScheduleRepository;

@Service
public class AdminPregnancyFoodService 
{
	  private final PregnancyCareWeekRepository weekRepository;
	  private final PregnancyFoodScheduleRepository scheduleRepository;
	
	  public AdminPregnancyFoodService(PregnancyCareWeekRepository weekRepository,	
			  PregnancyFoodScheduleRepository scheduleRepository) 
	  {
		super();
		this.weekRepository = weekRepository;
		this.scheduleRepository = scheduleRepository;
	  	}

	  private static final Set<String> DAYS = Set.of( "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday");
  
	  private static final Set<String> MEALS = Set.of("BREAKFAST", "FRUITS", "LUNCH","EVENING_SNACK", "DINNER");
	  
	  @Transactional
	  public void saveMealOptions(Integer weekNumber,String day,String mealType,
			  						String mealTime, List<String> foodOptions)
	  {
		  if(weekNumber == null || weekNumber < 1 || weekNumber >40)
		  {
			
			  throw new IllegalArgumentException("Select a Valid Pregnancy Week");
		  }
		  
		  if(day == null || !DAYS.contains(day))
		  {
			  throw new IllegalArgumentException("Select a valid day.");
		  }
		  
		  if (mealType == null || !MEALS.contains(mealType))
		  {
	            throw new IllegalArgumentException("Select a valid meal type.");
		  }

		  if (mealTime == null || mealTime.isBlank()|| mealTime.length() > 30) 
		  {
			  throw new IllegalArgumentException("Enter a valid meal time.");
		  }
		  

	        if (foodOptions == null || foodOptions.size() != 3 || foodOptions.stream().anyMatch(Objects::isNull)) 
	        {
	            throw new IllegalArgumentException("Enter exactly three food options.");
	        }



	        List<String> options = foodOptions.stream()
								                .map(String::trim)
								                .toList();

	        if (options.stream().anyMatch(
	        							name -> name.isBlank() || name.length() > 150) || options.stream()
										                    .map(String::toLowerCase)
										                    .distinct().count() != 3) 
	        {
	        	throw new IllegalArgumentException("Enter three different valid food names.");
	        }
	        
		  
		  PregnancyCareWeek week= weekRepository
				  						.findByWeekNumber(weekNumber)
				  						.orElseThrow(() -> new IllegalArgumentException("Pregnancy week not found"));
		  
		  PregnancyFoodSchedule schedule = scheduleRepository.
				  									findByPregnancyCareWeek_WeekNumberAndDayOfWeek(weekNumber,day)
				  										.orElseGet(()-> {
				  												PregnancyFoodSchedule newSchedule = new PregnancyFoodSchedule();
				  												newSchedule.setPregnancyCareWeek(week);
				  												newSchedule.setDayOfWeek(day);
				  												newSchedule.setDayDescription( "Daily meal suggestions for " + day);
				  								
				  												return newSchedule;
				  												});
     for(PregnancyFoodItem  oldItem : schedule.getFoodItems())
     {
    	 if (mealType.equals(oldItem.getMealType())) 
    	 {
             oldItem.setActive(false);
         }
     }
     
     for(int i=0;i<options.size();i++)
     {
    	 PregnancyFoodItem item = new PregnancyFoodItem();
    	 item.setMealType(mealType);
          item.setMealTime(mealTime);
          item.setFoodName(options.get(i));
          item.setFoodDescription("Choose Sutable portions & prepare safety");
          item.setDisplayOrder(i + 1);
          item.setActive(true);

          schedule.addFoodItem(item);
     }
     scheduleRepository.save(schedule);

     }
	  @Transactional(readOnly = true)
	    public PregnancyFoodSchedule getSchedule(
	            Integer weekNumber, String day) {

	        return scheduleRepository
	                .findByPregnancyCareWeek_WeekNumberAndDayOfWeek(
	                        weekNumber, day)
	                .orElse(null);
	  }
	  
}
