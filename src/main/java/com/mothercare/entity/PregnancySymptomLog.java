
package com.mothercare.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "pregnancy_symptom_logs")
public class PregnancySymptomLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "symptom_id")
    private Long symptomId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pregnancy_id", nullable = false)
    private PregnancyProfile pregnancyProfile;

    @Column(name = "symptom_name",nullable = false,length = 100)
    private String symptomName;

    @Column(name = "severity",nullable = false,length = 20)
    private String severity;

    @Lob
    @Column(name = "notes" ,length = 150)
    private String notes;

    @Column(name = "experienced_on", nullable = false)
    private LocalDate experiencedOn;

    @Column(name = "created_at",
            nullable = false,
            updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // Getters and Setters

    public Long getSymptomId() {
        return symptomId;
    }

    public void setSymptomId(Long symptomId) {
        this.symptomId = symptomId;
    }

    public PregnancyProfile getPregnancyProfile() {
        return pregnancyProfile;
    }

    public void setPregnancyProfile(
            PregnancyProfile pregnancyProfile) {
        this.pregnancyProfile = pregnancyProfile;
    }

    public String getSymptomName() {
        return symptomName;
    }

    public void setSymptomName(String symptomName) {
        this.symptomName = symptomName;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDate getExperiencedOn() {
        return experiencedOn;
    }

    public void setExperiencedOn(LocalDate experiencedOn) {
        this.experiencedOn = experiencedOn;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
