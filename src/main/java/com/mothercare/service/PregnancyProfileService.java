
package com.mothercare.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.dto.PregnancyProfileRequest;
import com.mothercare.entity.PregnancyProfile;
import com.mothercare.entity.User;
import com.mothercare.repository.PregnancyProfileRepository;

@Service
public class PregnancyProfileService 
{

    private final PregnancyProfileRepository pregnancyProfileRepository;

    public PregnancyProfileService(PregnancyProfileRepository pregnancyProfileRepository) 
    {
        this.pregnancyProfileRepository = pregnancyProfileRepository;
    }

    @Transactional
    public PregnancyProfile savePregnancyProfile(PregnancyProfileRequest request, User user) 
    {

        String source = request.getDueDateSource();

        if (!List.of("LMP", "ULTRASOUND", "DOCTOR").contains(source)) 
        {
            throw new IllegalArgumentException("Invalid due date source");
        }

        LocalDate lmpDate = request.getLmpDate();
        LocalDate expectedDueDate = request.getExpectedDueDate();

        if ("LMP".equals(source))
        {

            if (lmpDate == null) 
            {
                throw new IllegalArgumentException("Please provide the LMP date");
            }

            if (lmpDate.isAfter(LocalDate.now())) 
            {
                throw new IllegalArgumentException("LMP date cannot be in the future");
            }

            expectedDueDate = lmpDate.plusDays(280);

        } else 
        {

            if (expectedDueDate == null) 
            {
                throw new IllegalArgumentException("Please provide the expected due date");
            }

            if (expectedDueDate.isBefore(LocalDate.now())) 
            {
                throw new IllegalArgumentException("Expected due date cannot be in the past");
            }

            lmpDate = null;
        }

        boolean activePregnancyExists = pregnancyProfileRepository.existsByUserAndPregnancyStatus(user, "ACTIVE");

        if (activePregnancyExists) 
        {
            throw new IllegalStateException("An active pregnancy profile already exists");
        }

        PregnancyProfile profile = new PregnancyProfile();

        profile.setUser(user);
        profile.setLmpDate(lmpDate);
        profile.setExpectedDueDate(expectedDueDate);
        profile.setDueDateSource(source);
        profile.setPregnancyStatus("ACTIVE");

        return pregnancyProfileRepository.save(profile);
    }

    @Transactional(readOnly = true)
    public List<PregnancyProfile> getPregnancyProfiles(User user) 
    {
        return pregnancyProfileRepository.findByUser(user);
    }

    @Transactional(readOnly = true)
    public List<PregnancyProfile> getActivePregnancyProfiles(User user) 
    {
        return pregnancyProfileRepository.findByUserAndPregnancyStatus(user, "ACTIVE");
    }
    
    
    @Transactional
    public void confirmDelivery(Long pregnancyId, LocalDate actualDeliveryDate, User user)
    {
    	LocalDate today = LocalDate.now(ZoneId.of("Asia/Kolkata"));
    	
    	if(actualDeliveryDate == null)
    	{
    		 throw new IllegalArgumentException("Please enter the actual delivery date.");
    	}
    	 if (actualDeliveryDate.isAfter(today))
    	 {
    		 throw new IllegalArgumentException("Delivery date cannot be in the future.");
    	 }
    	
    	 
    	 
    	 PregnancyProfile profile  = pregnancyProfileRepository
    			 								.findByPregnancyIdAndUser(pregnancyId, user)
    			 								.orElseThrow(()-> new IllegalArgumentException("Pregnancy profile not found."));
    	 
    	 if (!"ACTIVE".equals(profile.getPregnancyStatus())) 
    	 {
    	        throw new IllegalStateException("This pregnancy profile is already inactive.");
    	 }
    	 
    	 LocalDate pregnancyStart = profile.getLmpDate();

    	    if (pregnancyStart == null && profile.getExpectedDueDate() != null)
    	    {
    	    	pregnancyStart =profile.getExpectedDueDate().minusDays(280);
    	    }
    	    
    	    if(pregnancyStart != null  && actualDeliveryDate.isBefore(pregnancyStart))
    	    {
    	    	throw new IllegalArgumentException("Delivery date cannot be before the pregnancy start date.");
    	    }
    	    
    	    profile.setActualDeliveryDate(actualDeliveryDate);

    	    profile.setPregnancyOutcome("DELIVERED");

    	    profile.setPregnancyStatus("INACTIVE");

    	    profile.setCompletedAt(LocalDateTime.now( ZoneId.of("Asia/Kolkata")));
    	    pregnancyProfileRepository.save(profile);
    }
    
    
    public String getDeliveryReminder(PregnancyProfile profile)
    {
    	if(profile == null)
    	{
    		return "";
    	}
    	
    	if(!"ACTIVE".equals(profile.getPregnancyStatus()))
    	{
    		return "";
    	}
    	
    	LocalDate expectedDate = profile.getExpectedDueDate();
    	if(expectedDate == null)
    	{
    		return "";
    	}
    	
    	LocalDate today =LocalDate.now(ZoneId.of("Asia/Kolkata"));  	
    	
    	long remainingDays  = ChronoUnit.DAYS.between(today, expectedDate);
    	
    	if(remainingDays < 0)
    	{
    		return "Your estimated delivery date has passed. "
    	             + "Please contact your healthcare provider "
    	             + "for guidance and update your pregnancy status.";
    	}
    	
    	  if (remainingDays == 0) 
    	  {
    		  return "Today is your estimated delivery date. "
    	             + "Wishing you a safe delivery and good health.";
    	  }

    	  if (remainingDays <= 14) 
    	  {
    		  return "Your estimated delivery date is approaching. "
    	             + "Wishing you and your baby good health "
    	             + "and a safe delivery.";
    	  }
    	
		return "";	
    }    
    
    
 // GET LATEST DELIVERED PREGNANCY

 @Transactional(readOnly = true)
 public Optional<PregnancyProfile>getLatestDeliveredPregnancy(User user) 
 {
	 return pregnancyProfileRepository
         .findByUser(user)
         .stream()
         .filter(profile ->
             "INACTIVE".equals(profile.getPregnancyStatus()))
         .filter(profile ->
             "DELIVERED".equals(profile.getPregnancyOutcome()))
         .filter(profile ->
             profile.getActualDeliveryDate() != null)
         .max(Comparator.comparing( PregnancyProfile::getActualDeliveryDate)	);
 }

  }
