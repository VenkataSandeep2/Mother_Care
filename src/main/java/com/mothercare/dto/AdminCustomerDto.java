package com.mothercare.dto;

public class AdminCustomerDto {

    private final long userId;

    private final String fullName;

    private final String email;

    private final String mobileNumber;

    private final String status;

    public AdminCustomerDto(
            long userId,
            String fullName,
            String email,
            String mobileNumber,
            String status) {

        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.status = status;
    }

    public long getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getStatus() {
        return status;
    }
}