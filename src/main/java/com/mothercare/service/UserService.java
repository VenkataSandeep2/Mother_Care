
package com.mothercare.service;

import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.entity.User;
import com.mothercare.dto.RegistrationRequest;
import com.mothercare.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

 
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
    
    @Transactional
    public Long registerUser(RegistrationRequest request) 
    {

        String mobileNumber = request.getMobileNumber().trim();
        if (userRepository.existsByMobileNumber(mobileNumber)) 
        {
            throw new IllegalArgumentException("This mobile number is already registered");
        }
        String email = request.getEmail();

        if (email != null && !email.isBlank()) 
        {

            email = email.trim().toLowerCase(Locale.ROOT);
            if (userRepository.existsByEmail(email)) 
            {
                throw new IllegalArgumentException("This email address is already registered");
            }

        }
        
        else 
        	{
            email = null;
        	}
        if (!request.getPassword().equals(request.getConfirmPassword())) 
        	{
            throw new IllegalArgumentException("Password and confirm password do not match");
        	}

        // Create User entity
        User user = new User();

        user.setFullName(request.getFullName().trim());
        user.setMobileNumber(mobileNumber);
        user.setEmail(email);

        // Hash password using BCrypt
        String encodedPassword =passwordEncoder.encode(request.getPassword());

        user.setPassword(encodedPassword);

        // Save user in MySQL
        User savedUser = userRepository.save(user);

        // Return generated MySQL primary key
        return savedUser.getUserId();
    }
}
