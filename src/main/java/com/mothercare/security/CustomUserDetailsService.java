
package com.mothercare.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mothercare.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService 
{

    private final UserRepository userRepository;
    
    public CustomUserDetailsService(UserRepository userRepository) 
    {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String mobileNumber) throws UsernameNotFoundException 
    {
        com.mothercare.entity.User user = userRepository.findByMobileNumber(mobileNumber)
                    			.orElseThrow(() ->
                        new UsernameNotFoundException("Invalid mobile number or password") 	);

        if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) 
        {
            throw new UsernameNotFoundException("Invalid mobile number or password");
        }

        return User.withUsername(user.getMobileNumber())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}
