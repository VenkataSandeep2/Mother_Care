
package com.mothercare.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegistrationRequest {

    // Full name
    @NotBlank(message = "Full name is required")
    @Size(min = 3, max = 50,
          message = "Full name must contain 3 to 50 characters")
    private String fullName;

    // Indian mobile number
    @NotBlank(message = "Mobile number is required")
    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Enter a valid 10-digit Indian mobile number"
    )
    private String mobileNumber;

    // Email is optional
    @Email(message = "Enter a valid email address")
    private String email;

    // Password
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 72,
          message = "Password must contain 8 to 72 characters")
    private String password;

    // Confirm password
    @NotBlank(message = "Please confirm your password")
    private String confirmPassword;

    // Terms acceptance
    @AssertTrue(message = "You must accept the terms and conditions")
    private boolean termsAccepted;

    // Password matching validation
    @AssertTrue(message = "Password and confirm password must match")
    public boolean isPasswordMatching() {
        return password != null
                && password.equals(confirmPassword);
    }

    // Getters and Setters

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public boolean isTermsAccepted() {
        return termsAccepted;
    }

    public void setTermsAccepted(boolean termsAccepted) {
        this.termsAccepted = termsAccepted;
    }
}
