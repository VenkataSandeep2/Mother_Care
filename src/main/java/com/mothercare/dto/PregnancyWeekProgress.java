
package com.mothercare.dto;

import java.time.LocalDate;

public class PregnancyWeekProgress {

    private int pregnancyWeek;
    private int additionalDays;
    private long totalPregnancyDays;
    private long remainingDays;
    private int trimester;
    private LocalDate expectedDueDate;

    public int getPregnancyWeek() {
        return pregnancyWeek;
    }

    public void setPregnancyWeek(int pregnancyWeek) {
        this.pregnancyWeek = pregnancyWeek;
    }

    public int getAdditionalDays() {
        return additionalDays;
    }

    public void setAdditionalDays(int additionalDays) {
        this.additionalDays = additionalDays;
    }

    public long getTotalPregnancyDays() {
        return totalPregnancyDays;
    }

    public void setTotalPregnancyDays(long totalPregnancyDays) {
        this.totalPregnancyDays = totalPregnancyDays;
    }

    public long getRemainingDays() {
        return remainingDays;
    }

    public void setRemainingDays(long remainingDays) {
        this.remainingDays = remainingDays;
    }

    public int getTrimester() {
        return trimester;
    }

    public void setTrimester(int trimester) {
        this.trimester = trimester;
    }

    public LocalDate getExpectedDueDate() {
        return expectedDueDate;
    }

    public void setExpectedDueDate(LocalDate expectedDueDate) {
        this.expectedDueDate = expectedDueDate;
    }
}
