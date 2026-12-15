
package com.mothercare.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.entity.PregnancyFoodItem;
import com.mothercare.entity.PregnancyFoodSchedule;
import com.mothercare.entity.PregnancyFoodSelection;
import com.mothercare.entity.PregnancyProfile;
import com.mothercare.repository.PregnancyFoodSelectionRepository;

@Service
public class PregnancyFoodSelectionService {

    private final PregnancyFoodSelectionRepository repository;

    private final PregnancyCareService pregnancyCareService;

    public static final List<String> MEAL_TYPES = List.of(
										    		"BREAKFAST","FRUITS", "LUNCH",
										    		"EVENING_SNACK","DINNER" );

    public static final List<String> DAYS = List.of(
									        "Monday","Tuesday","Wednesday",
									        "Thursday","Friday","Saturday","Sunday" );

   

    public PregnancyFoodSelectionService(PregnancyFoodSelectionRepository repository,
			PregnancyCareService pregnancyCareService) {
		super();
		this.repository = repository;
		this.pregnancyCareService = pregnancyCareService;
	}
    
    // 1. SAVE SELECTED FOODS
    
    @Transactional
    public void saveSelectedFoods(
            PregnancyProfile profile, Integer weekNumber,
            String dayOfWeek,Map<String, Long> selectedFoods) 
    {

        validateProfile(profile);
        validateWeekAndDay(weekNumber, dayOfWeek);

        if (!selectedFoods.keySet().equals(new java.util.HashSet<>(MEAL_TYPES))) 
        {

            throw new IllegalArgumentException("Please select one food from every meal category.");
        }

        PregnancyFoodSchedule schedule = pregnancyCareService.getFoodSchedule(weekNumber,dayOfWeek);

        if (schedule == null) 
        {
            throw new IllegalArgumentException("Food schedule is not available.");
        }

        List<PregnancyFoodSelection> selections = new ArrayList<>();

        for (String mealType : MEAL_TYPES) 
        {
            Long foodId = selectedFoods.get(mealType);

            // Validate that the selected food belongs
            // to the requested week, day and meal.

            PregnancyFoodItem food =schedule.getFoodItems()
				                    .stream()
				                    .filter(item -> Objects.equals( item.getFoodItemId(), foodId))
				                    .filter(item -> mealType.equals(item.getMealType()))
				                    .filter(item -> Boolean.TRUE.equals(item.getActive()))
				                    .findFirst()
				                    
				                    .orElseThrow(() -> new IllegalArgumentException( "Invalid food selection for "+ mealType));

            // Find existing selection or create a new one.
            
            PregnancyFoodSelection selection = repository
                    .findByPregnancyProfile_PregnancyIdAndWeekNumberAndDayOfWeekAndMealType(
                        profile.getPregnancyId(),
                        weekNumber,
                        dayOfWeek,
                        mealType)
                    .orElseGet(PregnancyFoodSelection::new);

            // Preserve completion when the same food
            // is selected again.

            boolean foodChanged = !Objects.equals( selection.getFoodItemId(),
            						food.getFoodItemId());

            if (foodChanged) 
            {

                selection.setCompleted(false);
                selection.setCompletedAt(null);
            }

            selection.setPregnancyProfile(profile);
            selection.setWeekNumber(weekNumber);
            selection.setDayOfWeek(dayOfWeek);
            selection.setMealType(mealType);
            selection.setFoodItemId(food.getFoodItemId());
            selection.setFoodName(food.getFoodName());
            selections.add(selection);
        }

        repository.saveAll(selections);
    }

    // 2. UPDATE COMPLETION STATUS

    @Transactional
    public void updateCompletion(PregnancyProfile profile, Long selectionId,
    		Integer weekNumber,String dayOfWeek, boolean completed) 
    { 
        validateProfile(profile);
        validateWeekAndDay(weekNumber, dayOfWeek);

        PregnancyFoodSelection selection = repository
					                .findBySelectionIdAndPregnancyProfile_PregnancyId(
					                    selectionId, 
					                    profile.getPregnancyId())
					                .orElseThrow(() -> new IllegalArgumentException( "Food selection not found."));

        if (!Objects.equals( selection.getWeekNumber(), weekNumber)
                || !dayOfWeek.equals(selection.getDayOfWeek())) 
        {
        	throw new IllegalArgumentException("Invalid food selection.");
        }

        if (selection.isCompleted() == completed) {
            return;
        }

        selection.setCompleted(completed);

        selection.setCompletedAt(
            completed ? LocalDateTime.now() : null
        );

        repository.save(selection);
    }

    // ==========================================
    // 3. GET DAILY SELECTED FOODS
    // ==========================================

    @Transactional(readOnly = true)
    public List<PregnancyFoodSelection> getDailySelections(
            Long pregnancyId,
            Integer weekNumber,
            String dayOfWeek) {

        if (dayOfWeek == null) {
            return List.of();
        }

        validateWeekAndDay(weekNumber, dayOfWeek);

        return repository
            .findByPregnancyProfile_PregnancyIdAndWeekNumberAndDayOfWeek(
                pregnancyId,
                weekNumber,
                dayOfWeek)
            .stream()
            .sorted(Comparator.comparingInt(
                item -> MEAL_TYPES.indexOf(item.getMealType())))
            .toList();
    }

    // ==========================================
    // 4. GET WEEKLY SELECTED FOODS
    // ==========================================

    @Transactional(readOnly = true)
    public List<PregnancyFoodSelection> getWeeklySelections(Long pregnancyId,Integer weekNumber) 
    {
        return repository
            .findByPregnancyProfile_PregnancyIdAndWeekNumber(pregnancyId, weekNumber)
            .stream()
            .sorted(
                Comparator
                    .comparingInt((PregnancyFoodSelection food) ->
                            					DAYS.indexOf(food.getDayOfWeek())
                    				)
                    .thenComparingInt(food ->
                            MEAL_TYPES.indexOf(food.getMealType())
                    				)
            )
            .toList();
    }
    
 // ==========================================
 // CALCULATE PREGNANCY WEEK DATES
 // ==========================================

 public Map<String, String> getWeeklyDates(
         LocalDate lmpDate,
         Integer weekNumber) {

     Map<String, String> weeklyDates =
         new LinkedHashMap<>();

     if (lmpDate == null
             || weekNumber == null
             || weekNumber < 1
             || weekNumber > 40) {

         return weeklyDates;
     }

     LocalDate weekStartDate =
         lmpDate.plusWeeks(weekNumber - 1L);

     DateTimeFormatter formatter =
         DateTimeFormatter.ofPattern(
             "dd MMM yyyy",
             Locale.ENGLISH
         );

     for (String day : DAYS) {

         DayOfWeek dayOfWeek =
             DayOfWeek.valueOf(
                 day.toUpperCase(Locale.ROOT)
             );

         LocalDate scheduledDate =
             weekStartDate.with(
                 TemporalAdjusters.nextOrSame(dayOfWeek)
             );

         weeklyDates.put(
             day,
             scheduledDate.format(formatter)
         );
     }

     return weeklyDates;
 }
 
//==========================================
//FORMAT FOOD COMPLETION DATE AND TIME
//==========================================

public Map<Long, String> getCompletionDates(
      List<PregnancyFoodSelection> selections) {

  Map<Long, String> completionDates =
      new LinkedHashMap<>();

  DateTimeFormatter formatter =
      DateTimeFormatter.ofPattern(
          "dd MMM yyyy, hh:mm a",
          Locale.ENGLISH
      );

  for (PregnancyFoodSelection selection : selections) {

      if (selection.isCompleted()
              && selection.getCompletedAt() != null) {

          completionDates.put(
              selection.getSelectionId(),
              selection.getCompletedAt()
                  .format(formatter)
          );

      } else {

          completionDates.put(
              selection.getSelectionId(),
              "-"
          );
      }
  }

  return completionDates;
}

    // ==========================================
    // 5. CALCULATE WEEKLY PERCENTAGE
    // ==========================================

    @Transactional(readOnly = true)
    public int getWeeklyPercentage(
            Long pregnancyId,
            Integer weekNumber) {

        long completed =
            repository
                .countByPregnancyProfile_PregnancyIdAndWeekNumberAndCompletedTrue(
                    pregnancyId,
                    weekNumber);

        return (int) Math.round(
            completed * 100.0 / 35
        );
    }
    
    

    // ==========================================
    // 6. CALCULATE DAILY PERCENTAGE
    // ==========================================

    @Transactional(readOnly = true)
    public int getDailyPercentage(
            Long pregnancyId,
            Integer weekNumber,
            String dayOfWeek) {

        if (dayOfWeek == null) {
            return 0;
        }

        long completed =
            repository
                .countByPregnancyProfile_PregnancyIdAndWeekNumberAndDayOfWeekAndCompletedTrue(
                    pregnancyId,
                    weekNumber,
                    dayOfWeek);

        return (int) Math.round(
            completed * 100.0 / 5
        );
    }

    // ==========================================
    // 7. GET ALL SEVEN DAYS' PROGRESS
    // ==========================================

    @Transactional(readOnly = true)
    public Map<String, Integer> getWeeklyDayProgress(
            Long pregnancyId,
            Integer weekNumber) {

        List<PregnancyFoodSelection> selections =
            getWeeklySelections(pregnancyId, weekNumber);

        Map<String, Integer> progress =
            new LinkedHashMap<>();

        for (String day : DAYS) {

            long completed = selections.stream()
                .filter(item ->
                    day.equals(item.getDayOfWeek()))
                .filter(PregnancyFoodSelection::isCompleted)
                .count();

            progress.put(day, (int) (completed * 20));
        }

        return progress;
    }

    // ==========================================
    // 8. VALIDATION
    // ==========================================

    private void validateProfile(PregnancyProfile profile) {

        if (profile == null
                || !"ACTIVE".equals(profile.getPregnancyStatus())) {

            throw new IllegalArgumentException(
                "An active pregnancy profile is required.");
        }
    }

    private void validateWeekAndDay(
            Integer weekNumber,
            String dayOfWeek) {

        if (weekNumber == null
                || weekNumber < 1
                || weekNumber > 40) {

            throw new IllegalArgumentException(
                "Invalid pregnancy week.");
        }

        if (!DAYS.contains(dayOfWeek)) {

            throw new IllegalArgumentException(
                "Invalid day.");
        }
    }
}
