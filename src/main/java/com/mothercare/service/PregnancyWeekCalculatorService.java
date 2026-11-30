
package com.mothercare.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

import com.mothercare.dto.PregnancyWeekProgress;
import com.mothercare.entity.PregnancyProfile;

@Service
public class PregnancyWeekCalculatorService {

    public PregnancyWeekProgress calculateProgress(
            PregnancyProfile profile) {

        if (profile == null) {
            throw new IllegalArgumentException(
                    "Pregnancy profile is required");
        }

        LocalDate today = LocalDate.now();
        LocalDate pregnancyStartDate;
        LocalDate expectedDueDate = profile.getExpectedDueDate();

        String source = profile.getDueDateSource();

        if ("LMP".equals(source)) {

            pregnancyStartDate = profile.getLmpDate();

            if (pregnancyStartDate == null) {
                throw new IllegalStateException(
                        "LMP date is missing from pregnancy profile");
            }

        } else if ("ULTRASOUND".equals(source)
                || "DOCTOR".equals(source)) {

            if (expectedDueDate == null) {
                throw new IllegalStateException(
                        "Expected due date is missing");
            }

            pregnancyStartDate = expectedDueDate.minusDays(280);

        } else {
            throw new IllegalStateException(
                    "Invalid pregnancy date source");
        }

        if (pregnancyStartDate.isAfter(today)) {
            throw new IllegalStateException(
                    "Pregnancy start date cannot be in the future");
        }

        long totalDays = ChronoUnit.DAYS.between(
                pregnancyStartDate, today);

        int completedWeeks = (int) (totalDays / 7);
        int additionalDays = (int) (totalDays % 7);

        int trimester;

        if (completedWeeks < 14) {
            trimester = 1;
        } else if (completedWeeks < 28) {
            trimester = 2;
        } else {
            trimester = 3;
        }

        long remainingDays = ChronoUnit.DAYS.between(
                today, expectedDueDate);

        PregnancyWeekProgress progress =
                new PregnancyWeekProgress();

        progress.setPregnancyWeek(completedWeeks);
        progress.setAdditionalDays(additionalDays);
        progress.setTotalPregnancyDays(totalDays);
        progress.setRemainingDays(remainingDays);
        progress.setTrimester(trimester);
        progress.setExpectedDueDate(expectedDueDate);

        return progress;
    }
}
