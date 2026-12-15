package com.mothercare.entity;

import java.time.LocalDateTime;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
@Entity
@Table(name ="users")
public class User 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="user_id")
	private long userId;
	
	@Column(name ="full_name" ,length = 100)
	private String fullName;
	
	@Column(name = "email", length = 150)
	private String email;
	
	@Column(name ="mobile_number" ,length=15)
	private String mobileNumber;
	
	@Column(name="password" ,length = 255)
	private String password;
	
	@Column(name = "age")
	private Integer age;

	@Column(name = "gender", length = 20)
	private String gender;
	
	@Column(name="role" ,length=20)
	private String role;
	
	@Column(name ="status",length =255)
	private String status;
	
	@Column(name ="email_verified")
	 private Boolean emailVerified;
	
	@Column(name = "mobile_verified")
	 private Boolean mobileVerified;
	
	@Column(name = "created_at", insertable = false, updatable = false)
	 private LocalDateTime createdAt;
	
	   @Column(name = "updated_at", insertable = false, updatable = false)
	  private LocalDateTime updatedAt;
	   
	   @Column(name = "onboarding_completed", nullable = false)
	   private Boolean onboardingCompleted = false;

	   @Column(name = "journey_type", length = 30)
	   private String journeyType;

	   @Column(name = "onboarding_completed_at")
	   private LocalDateTime onboardingCompletedAt;
	   
	   @Column(name = "security_question", length = 200)
	   private String securityQuestion;

	   @Column(name = "security_answer", length = 255)
	   private String securityAnswer;
	  
	   @PrePersist
	   public void prePersist() {

	       if (role == null) {
	           role = "USER";
	       }

	       if (status == null) {
	           status = "ACTIVE";
	       }

	       if (emailVerified == null) {
	           emailVerified = false;
	       }

	       if (mobileVerified == null) {
	           mobileVerified = false;
	       }
	   }

	  public long getUserId() {
		  return userId;
	  }

	  public void setUserId(long userId) {
		  this.userId = userId;
	  }

	  public String getFullName() {
		  return fullName;
	  }

	  public void setFullName(String fullName) {
		  this.fullName = fullName;
	  }

	  public String getEmail() {
		  return email;
	  }

	  public void setEmail(String email) {
		  this.email = email;
	  }

	  public String getMobileNumber() {
		  return mobileNumber;
	  }

	  public Boolean getOnboardingCompleted() {
		return onboardingCompleted;
	}

	  public void setOnboardingCompleted(Boolean onboardingCompleted) {
		  this.onboardingCompleted = onboardingCompleted;
	  }

	  public String getJourneyType() {
		  return journeyType;
	  }

	  public void setJourneyType(String journeyType) {
		  this.journeyType = journeyType;
	  }

	  public LocalDateTime getOnboardingCompletedAt() {
		  return onboardingCompletedAt;
	  }

	  public void setOnboardingCompletedAt(LocalDateTime onboardingCompletedAt) {
		  this.onboardingCompletedAt = onboardingCompletedAt;
	  }

	  public void setMobileNumber(String mobileNumber) {
		  this.mobileNumber = mobileNumber;
	  }

	  public String getPassword() {
		  return password;
	  }

	  public void setPassword(String password) {
		  this.password = password;
	  }

	  public Integer getAge() {
		  return age;
	  }

	  public void setAge(Integer age) {
		  this.age = age;
	  }

	  public String getGender() {
		  return gender;
	  }

	  public void setGender(String gender) {
		  this.gender = gender;
	  }

	  public String getRole() {
		  return role;
	  }

	  public void setRole(String role) {
		  this.role = role;
	  }

	  public String getStatus() {
		  return status;
	  }

	  public void setStatus(String status) {
		  this.status = status;
	  }

	  public Boolean getEmailVerified() {
		  return emailVerified;
	  }

	  public void setEmailVerified(Boolean emailVerified) {
		  this.emailVerified = emailVerified;
	  }

	  public Boolean getMobileVerified() {
		  return mobileVerified;
	  }

	  public void setMobileVerified(Boolean mobileVerified) {
		  this.mobileVerified = mobileVerified;
	  }

	  public LocalDateTime getCreatedAt() {
		  return createdAt;
	  }

	  public void setCreatedAt(LocalDateTime createdAt) {
		  this.createdAt = createdAt;
	  }

	  public LocalDateTime getUpdatedAt() {
		  return updatedAt;
	  }

	  public void setUpdatedAt(LocalDateTime updatedAt) {
		  this.updatedAt = updatedAt;
	  }

	  public String getSecurityQuestion() {
		  return securityQuestion;
	  }

	  public void setSecurityQuestion(String securityQuestion) {
		  this.securityQuestion = securityQuestion;
	  }

	  public String getSecurityAnswer() {
		  return securityAnswer;
	  }

	  public void setSecurityAnswer(String securityAnswer) {
		  this.securityAnswer = securityAnswer;
	  }
	  
	  
	  

}
