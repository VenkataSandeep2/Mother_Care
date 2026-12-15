
package com.mothercare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mothercare.entity.User;

public interface UserRepository extends JpaRepository<User, Long> 
{

    Optional<User> findByMobileNumber(String mobileNumber);

    boolean existsByMobileNumber(String mobileNumber);

    boolean existsByEmail(String email);

    boolean existsByEmailAndUserIdNot(String email,Long userId);
    
    long countByRoleIgnoreCase(String role);

    long countByRoleIgnoreCaseAndStatusIgnoreCase(String role, String status);
    
    List<User> findByRoleIgnoreCaseOrderByUserIdDesc(String role);

    List<User> findByRoleIgnoreCaseAndStatusIgnoreCaseOrderByUserIdDesc(String role, String status);

}
