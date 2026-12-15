package com.mothercare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mothercare.entity.PregnancyFoodSelection;

public interface PregnancyFoodSelectionRepository extends JpaRepository<PregnancyFoodSelection, Long>
{

	List<PregnancyFoodSelection> findByPregnancyProfile_PregnancyIdAndWeekNumber(Long pregnancyId,Integer weekNummber);
	
	List<PregnancyFoodSelection> findByPregnancyProfile_PregnancyIdAndWeekNumberAndDayOfWeek(Long pregnancyId,Integer weekNummber ,String dayOfWeek);
	
	Optional<PregnancyFoodSelection> findByPregnancyProfile_PregnancyIdAndWeekNumberAndDayOfWeekAndMealType(Long pregnancyId,Integer weekNummber,String dayOfWeek,String mealType);
	
	Optional<PregnancyFoodSelection> findBySelectionIdAndPregnancyProfile_PregnancyId(Long selectionId, Long pregnancyId);
	
	long countByPregnancyProfile_PregnancyIdAndWeekNumberAndCompletedTrue(Long pregnancyId,Integer weekNumber);
	
	long countByPregnancyProfile_PregnancyIdAndWeekNumberAndDayOfWeekAndCompletedTrue(Long pregnancyId,Integer weekNumber,String dayOfWeek);
	
}
