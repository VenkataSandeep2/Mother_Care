
package com.mothercare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class VerifySecurityAnswerRequest 
{

    @NotBlank(message = "Security answer is required")
    @Size(max = 100, message = "Answer cannot exceed 100 characters")

    private String answer;

    public String getAnswer() 
    {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}
