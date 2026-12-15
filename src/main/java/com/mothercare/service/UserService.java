
package com.mothercare.service;

import java.util.Locale;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.dto.ProfileUpdateRequest;
import com.mothercare.dto.RegistrationRequest;
import com.mothercare.entity.User;
import com.mothercare.repository.UserRepository;

@Service
public class UserService 
{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder) 
    {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    
    // EXISTING REGISTRATION FUNCTIONALITY
    
    @Transactional
    public Long registerUser(RegistrationRequest request) {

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

        User user = new User();

        user.setFullName(request.getFullName().trim());
        user.setMobileNumber(mobileNumber);
        user.setEmail(email);

        String encodedPassword =passwordEncoder.encode(request.getPassword());

        user.setPassword(encodedPassword);

        User savedUser = userRepository.save(user);

        return savedUser.getUserId();
    }

    // GET LOGGED-IN USER

    @Transactional(readOnly = true)
    public User getUserByMobileNumber(String mobileNumber) 
    {
    	return userRepository.findByMobileNumber(mobileNumber)
    				.orElseThrow(() ->new IllegalStateException("Logged-in user not found") );
    }

    // UPDATE USER PROFILE

    @Transactional
    public User updateUserProfile(String mobileNumber,ProfileUpdateRequest request) {



        User user = getUserByMobileNumber(mobileNumber);

        // Validate full name
        if (request.getFullName() == null || request.getFullName().isBlank()) 
        {

            throw new IllegalArgumentException("Full name is required");
        }

        user.setFullName(request.getFullName().trim());

        // Process email
        String email = request.getEmail();

        if (email != null && !email.isBlank()) 
        {

        	email = email.trim().toLowerCase(Locale.ROOT);

            if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) 
            {

                throw new IllegalArgumentException(
                    "Please enter a valid email address"
                );
            }

            if (userRepository.existsByEmailAndUserIdNot(email,user.getUserId())) 
            {
            	throw new IllegalArgumentException("This email address is already used by another account");
            }

        }
        else 
        {
            email = null;
        }

        user.setEmail(email);

        // Update age
        Integer age = request.getAge();

        if (age != null && (age < 13 || age > 100)) 
        {
        	throw new IllegalArgumentException("Please enter an age between 13 and 100");
        }

        user.setAge(age);

        // Update gender
        String gender = request.getGender();

        Set<String> allowedGenders = Set.of("Female","Male","Other","Prefer not to say");

        if (gender != null && !gender.isBlank()
                && !allowedGenders.contains(gender)) 
        {

            throw new IllegalArgumentException("Please select a valid gender");
        }

        user.setGender(gender == null || gender.isBlank() ? null : gender);

     // Update security question and answer.
     // If both are blank, preserve the existing recovery details.

     String securityQuestion = request.getSecurityQuestion();
     String securityAnswer = request.getSecurityAnswer();

     boolean questionProvided = securityQuestion !=  null && !securityQuestion.isBlank();

     boolean answerProvided =  securityAnswer != null && !securityAnswer.isBlank();

     if (questionProvided != answerProvided) 
     {
         throw new IllegalArgumentException("Please provide both a security question and its answer." );
     }

     if (questionProvided) 
     {

         securityQuestion = securityQuestion.trim();
         securityAnswer = securityAnswer.trim().toLowerCase(Locale.ROOT);

         Set<String> allowedQuestions = Set.of(
									        	"What is the name of your first school?",
									             "What is your childhood nickname?",
									             "In which city were you born?",
									             "What is the name of your favourite teacher?",
									             "What was the name of your first pet?" );

         if (!allowedQuestions.contains(securityQuestion)) 
         {
             throw new IllegalArgumentException("Please select a valid security question.");
         }

         if (securityAnswer.length() < 2 || securityAnswer.length() > 100) 
         {
             throw new IllegalArgumentException("Security answer must contain 2 to 100 characters.");
         }

         user.setSecurityQuestion(securityQuestion);
         user.setSecurityAnswer(passwordEncoder.encode(securityAnswer));
     }
        // Save updated user
        return userRepository.save(user);
    }
}
