package com.mothercare.service;

import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.dto.AdminCustomerDto;
import com.mothercare.entity.User;
import com.mothercare.repository.FoodProductRepository;
import com.mothercare.repository.UserRepository;

@Service
@Transactional(readOnly = true)
public class AdminDashboardService {

    private final UserRepository userRepository;

    private final FoodProductRepository productRepository;

    public AdminDashboardService(
            UserRepository userRepository,
            FoodProductRepository productRepository) 
    {
    	this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    public long getTotalCustomers() 
    {
    	return userRepository .countByRoleIgnoreCase("USER");
    }

    public long getActiveCustomers() 
    {
    	return userRepository .countByRoleIgnoreCaseAndStatusIgnoreCase("USER", "ACTIVE");
    }

    public long getInactiveCustomers() 
    {
    	return userRepository .countByRoleIgnoreCaseAndStatusIgnoreCase("USER", "INACTIVE");
    }

    public long getTotalProducts() 
    {
    	return productRepository.countByDeletedFalse();
    }

    public long getActiveProducts() 
    {
    	return productRepository.countByActiveTrueAndDeletedFalse();
    }

    public List<AdminCustomerDto> getCustomers(String status, String keyword) 
    {
    	List<User> users;

        if ("ACTIVE".equalsIgnoreCase(status) || "INACTIVE".equalsIgnoreCase(status)) {

            users = userRepository
                .findByRoleIgnoreCaseAndStatusIgnoreCaseOrderByUserIdDesc
                ("USER", status);

        } else {

            users = userRepository
                .findByRoleIgnoreCaseOrderByUserIdDesc("USER");
        }

        String searchText = keyword == null
                ? "" : keyword.trim().toLowerCase(Locale.ROOT);

        return users.stream()

                .filter(user -> searchText.isBlank()

                    || matches( user.getFullName(), searchText)

                    || matches( user.getMobileNumber(), searchText)

                    || matches( user.getEmail(), searchText))

                .map(user -> new AdminCustomerDto(

                        user.getUserId(),
                        user.getFullName(),
                        user.getEmail(),
                        user.getMobileNumber(),
                        user.getStatus()
                ))
                .toList();
    }

    private boolean matches( String value, String keyword) 
    {
    	return value != null && value.toLowerCase(Locale.ROOT).contains(keyword);
    }
}