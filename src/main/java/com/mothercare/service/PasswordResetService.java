
package com.mothercare.service;

import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.entity.User;
import com.mothercare.repository.UserRepository;

@Service
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    

    public PasswordResetService(UserRepository userRepository, PasswordEncoder passwordEncoder) 
    {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	// Find the saved security question using registered mobile number.
  
    @Transactional(readOnly = true)
    public String getSecurityQuestion(String mobileNumber) 
    {
    	User user = userRepository.findByMobileNumber(mobileNumber.trim() ).orElseThrow(() ->
								    				new IllegalArgumentException("Account or recovery details were not found."));
        if (user.getSecurityQuestion() == null || user.getSecurityAnswer() == null) 
        {

            throw new IllegalArgumentException("Security question is not configured. Please contact the application administrator.");
        }

        return user.getSecurityQuestion();
    }

    // Verify the answer against its stored BCrypt hash.
    @Transactional(readOnly = true)
    public Long verifySecurityAnswer(String mobileNumber,String answer) 
    {

        User user = userRepository.findByMobileNumber(mobileNumber.trim()
        											).orElseThrow(() ->new IllegalArgumentException("Invalid recovery details."));

        if (user.getSecurityQuestion() == null|| user.getSecurityAnswer() == null) 
        {
            throw new IllegalArgumentException("Recovery details are not configured.");
        }

        String normalizedAnswer =answer.trim().toLowerCase(Locale.ROOT);

        if (!passwordEncoder.matches(normalizedAnswer,user.getSecurityAnswer())) 
        {

            throw new IllegalArgumentException("Incorrect security answer. Please try again.");
        }

        return user.getUserId();
    }

    // Update the password after successful recovery verification.
    @Transactional
    public void resetPassword(Long userId, String newPassword) 
    {
    User user = userRepository.findById(userId)
    		.orElseThrow(() ->new IllegalArgumentException("User account was not found."));

        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);
    }
}
