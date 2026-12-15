
package com.mothercare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mothercare.entity.PregnancyFoodSchedule;

@Repository
public interface PregnancyFoodScheduleRepository extends JpaRepository<PregnancyFoodSchedule, Long> 
{
									// Retrieve one selected day's schedule with its food items.
	@EntityGraph(attributePaths = "foodItems")
    Optional<PregnancyFoodSchedule> findByPregnancyCareWeek_WeekNumberAndDayOfWeekAndPregnancyCareWeek_PublishedTrue(Integer weekNumber,String dayOfWeek);

    							// Retrieve all seven days for a selected week.
    @EntityGraph(attributePaths = "foodItems")
    List<PregnancyFoodSchedule> findByPregnancyCareWeek_WeekNumberAndPregnancyCareWeek_PublishedTrue(Integer weekNumber);

    							// Check whether a day already exists for a week.
    boolean existsByPregnancyCareWeek_WeekNumberAndDayOfWeek(Integer weekNumber,String dayOfWeek);
    
    
    @EntityGraph(attributePaths = "foodItems")
    Optional<PregnancyFoodSchedule> findByPregnancyCareWeek_WeekNumberAndDayOfWeek(Integer weekNumber,String dayOfWeek);
}
