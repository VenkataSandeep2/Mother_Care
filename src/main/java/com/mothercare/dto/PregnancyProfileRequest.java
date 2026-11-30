
package com.mothercare.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

public class PregnancyProfileRequest {

    @PastOrPresent(message = "LMP date cannot be in the future")
    private LocalDate lmpDate;

    @PastOrPresent(message = "Expected due date cannot be in the past")
    private LocalDate expectedDueDate;

    @NotNull(message = "Please select the due date source")
    @Pattern(
        regexp = "LMP|ULTRASOUND|DOCTOR",
        message = "Invalid due date source"
    )
    private String dueDateSource;

    public LocalDate getLmpDate() {
        return lmpDate;
    }

    public void setLmpDate(LocalDate lmpDate) {
        this.lmpDate = lmpDate;
    }

    public LocalDate getExpectedDueDate() {
        return expectedDueDate;
    }

    public void setExpectedDueDate(LocalDate expectedDueDate) {
        this.expectedDueDate = expectedDueDate;
    }

    public String getDueDateSource() {
        return dueDateSource;
    }

    public void setDueDateSource(String dueDateSource) {
        this.dueDateSource = dueDateSource;
    }
}
