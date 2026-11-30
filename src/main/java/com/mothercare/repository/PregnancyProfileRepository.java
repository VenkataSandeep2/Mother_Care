package com.mothercare.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.mothercare.entity.PregnancyProfile;
import com.mothercare.entity.User;

import java.util.List;
import java.util.Optional;


public interface PregnancyProfileRepository extends JpaRepository<PregnancyProfile, Long>
{
	List<PregnancyProfile> findByUser(User user);
	
	  Optional<PregnancyProfile> findByPregnancyIdAndUser(Long pregnancyId, User user);
	  
	  List<PregnancyProfile> findByUserAndPregnancyStatus(User user, String pregnancyStatus);

	  boolean existsByUserAndPregnancyStatus(User user, String pregnancyStatus);
}
