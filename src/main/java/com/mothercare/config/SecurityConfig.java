package com.mothercare.config;

import jakarta.servlet.DispatcherType;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.dao
        .DaoAuthenticationProvider;

import org.springframework.security.config.annotation.web
        .builders.HttpSecurity;

import org.springframework.security.crypto.password
        .PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import com.mothercare.security.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            CustomUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain( HttpSecurity http, DaoAuthenticationProvider authenticationProvider)
            throws Exception 
    {

        http

            .authenticationProvider(authenticationProvider)
            .authorizeHttpRequests(auth -> auth
                .dispatcherTypeMatchers(
                        DispatcherType.FORWARD,
                        DispatcherType.INCLUDE,
                        DispatcherType.ERROR)
                .permitAll()
                .requestMatchers(
                        "/",
                        "/about",
                        "/register",
                        "/login",
                        "/forgot-password",
                        "/verify-security-answer",
                        "/reset-password",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/uploads/nutrition/**",
                        "/error")
                .permitAll()

                .requestMatchers("/admin", "/admin/**")
                .hasRole("ADMIN")

                .requestMatchers(
                        "/dashboard",
                        "/pregnancy-care",
                        "/pregnancy-care/**",
                        "/pregnancy-profile",
                        "/pregnancy-profile/**",
                        "/nutrition",
                        "/nutrition/**",
                        "/physical-activity",
                        "/physical-activity/**",
                        "/profile",
                        "/profile/**")
                .hasRole("USER")
                .anyRequest()
                .authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .usernameParameter("username")
                .passwordParameter("password")
                .defaultSuccessUrl("/post-login", true)
                .failureUrl("/login?error")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            );
        return http.build();
    }
}