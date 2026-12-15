package com.mothercare.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mothercare.entity.PhysicalActivity;

public interface PhysicalActivityRepository extends JpaRepository<PhysicalActivity, Long>
{

	List<PhysicalActivity>findByUser_UserIdAndActivityDateBetweenOrderByActivityDateDescCreatedAtDesc
												(long UserId,LocalDate startDate,LocalDate endDate);
}
