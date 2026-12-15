
package com.mothercare.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.entity.PregnancyCareWeek;
import com.mothercare.entity.PregnancyFoodSchedule;
import com.mothercare.entity.PregnancyProfile;
import com.mothercare.entity.PregnancySymptomLog;
import com.mothercare.repository.PregnancyCareWeekRepository;
import com.mothercare.repository.PregnancyFoodScheduleRepository;
import com.mothercare.repository.PregnancySymptomLogRepository;

@Service
public class PregnancyCareService 
{

    private final PregnancyCareWeekRepository weekRepository;
    private final PregnancySymptomLogRepository symptomRepository;
    private final PregnancyFoodScheduleRepository foodScheduleRepository;

    

    public PregnancyCareService(PregnancyCareWeekRepository weekRepository,
			PregnancySymptomLogRepository symptomRepository, PregnancyFoodScheduleRepository foodScheduleRepository) {
		super();
		this.weekRepository = weekRepository;
		this.symptomRepository = symptomRepository;
		this.foodScheduleRepository = foodScheduleRepository;
	}

	// GET ALL PUBLISHED WEEKS
    @Transactional(readOnly = true)
    public List<PregnancyCareWeek> getPublishedWeeks() {

        return weekRepository
                .findByPublishedTrueOrderByWeekNumberAsc();
    }
    // GET ONE PREGNANCY WEEK

    @Transactional(readOnly = true)
    public PregnancyCareWeek getWeekContent(Integer weekNumber) 
    {

        if (weekNumber == null || weekNumber < 1 || weekNumber > 40) {

            throw new IllegalArgumentException("Pregnancy week must be between 1 and 40.");
        }

        return weekRepository
        					.findByWeekNumberAndPublishedTrue(weekNumber)
        					.orElse(null);
    }

    // GET SYMPTOM HISTORY
    
    @Transactional(readOnly = true)
    public List<PregnancySymptomLog> getSymptomHistory(PregnancyProfile profile) 
    {
        return symptomRepository
        					.findByPregnancyProfileOrderByExperiencedOnDesc(profile);
    }

    // SAVE SYMPTOM


    // GET FOOD SCHEDULE FOR A SELECTED WEEK AND DAY

    @Transactional(readOnly = true)
    public PregnancyFoodSchedule getFoodSchedule(
            Integer weekNumber,
            String dayOfWeek) {

        if (weekNumber == null || weekNumber < 1 || weekNumber > 40) {
            throw new IllegalArgumentException(
                "Pregnancy week must be between 1 and 40."
            );
        }

        if (dayOfWeek == null || dayOfWeek.isBlank()) {
            throw new IllegalArgumentException(
                "Please select a day."
            );
        }

        List<String> allowedDays = List.of(
            "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"
        );

        String selectedDay = allowedDays.stream()
            .filter(day -> day.equalsIgnoreCase(dayOfWeek.trim()))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(
                "Please select a valid day."
            ));

        return foodScheduleRepository
            .findByPregnancyCareWeek_WeekNumberAndDayOfWeekAndPregnancyCareWeek_PublishedTrue(
                weekNumber,
                selectedDay
            )
            .orElse(null);
    }

    @Transactional
    public PregnancySymptomLog saveSymptom(PregnancyProfile profile,String symptomName, String severity, String notes,LocalDate experiencedOn) 
    {

        if (profile == null) 
        {
            throw new IllegalArgumentException("An active pregnancy profile is required.");
        }

        if (symptomName == null || symptomName.isBlank()) 
        {
            throw new IllegalArgumentException("Please enter the symptom name.");
        }

        if (symptomName.trim().length() > 100) 
        {
            throw new IllegalArgumentException("Symptom name cannot exceed 100 characters.");
        }

        Set<String> allowedSeverity = Set.of("Mild","Moderate","Severe");

        if (severity == null || !allowedSeverity.contains(severity)) 
        {
            throw new IllegalArgumentException("Please select a valid severity.");
        }

        if (experiencedOn == null) 
        {
            throw new IllegalArgumentException("Please select the date.");
        }

        if (experiencedOn.isAfter(LocalDate.now())) 
        {
            throw new IllegalArgumentException("Symptom date cannot be in the future.");
        }

        if (notes != null && notes.length() > 3000) 
        {
            throw new IllegalArgumentException("Notes cannot exceed 3000 characters.");
        }

        PregnancySymptomLog log = new PregnancySymptomLog();

        log.setPregnancyProfile(profile);
        log.setSymptomName(symptomName.trim());
        log.setSeverity(severity);
        log.setNotes(notes == null || notes.isBlank() ? null : notes.trim() );
        log.setExperiencedOn(experiencedOn);

        return symptomRepository.save(log);
    }
}
