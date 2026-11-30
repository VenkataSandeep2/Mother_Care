package com.mothercare.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mothercare.entity.User;

public interface UserRepository extends JpaRepository<User, Long>
{
	Optional<User> findByMobileNumber (String mobileNumber);
	
	boolean existsByMobileNumber(String mobileNumber);
	
	//Optional<User> findByEmail(String email);
	
	boolean existsByEmail(String email);

}
