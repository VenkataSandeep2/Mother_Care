
package com.mothercare.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.dto.PregnancyProfileRequest;
import com.mothercare.entity.PregnancyProfile;
import com.mothercare.entity.User;
import com.mothercare.repository.PregnancyProfileRepository;

@Service
public class PregnancyProfileService {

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
}
