package com.mothercare.config;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mothercare.entity.User;
import com.mothercare.repository.UserRepository;

@Configuration
public class AdminAccountInitializer {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    AdminAccountInitializer.class);

    private static final int MAX_ADMINS = 2;

    @Bean
    CommandLineRunner configureAdminAccounts(
            UserRepository userRepository,
            @Value("${mothercare.admin.mobiles:}")
            String adminMobiles) {

        return args -> {

            if (adminMobiles == null ||
                    adminMobiles.isBlank()) {

                logger.info(
                    "No administrator provisioning configured.");

                return;
            }

            List<String> mobileNumbers =
                    Arrays.stream(adminMobiles.split(","))
                          .map(String::trim)
                          .filter(mobile -> !mobile.isBlank())
                          .distinct()
                          .toList();

            if (mobileNumbers.size() > MAX_ADMINS) {

                logger.error(
                    "Maximum two administrators are allowed.");

                return;
            }

            long adminCount =
                    userRepository.countByRoleIgnoreCase(
                            "ADMIN");

            for (String mobile : mobileNumbers) {

                User user = userRepository
                        .findByMobileNumber(mobile)
                        .orElse(null);

                if (user == null) {

                    logger.warn(
                        "Configured administrator account "
                        + "is not registered.");

                    continue;
                }

                if (!"ACTIVE".equalsIgnoreCase(
                        user.getStatus())) {

                    logger.warn(
                        "Administrator account must be active.");

                    continue;
                }

                if ("ADMIN".equalsIgnoreCase(
                        user.getRole())) {

                    logger.info(
                        "Account is already an administrator.");

                    continue;
                }

                if (!"USER".equalsIgnoreCase(
                        user.getRole())) {

                    logger.warn("Invalid account role.");

                    continue;
                }

                if (adminCount >= MAX_ADMINS) {

                    logger.warn(
                        "Maximum administrator limit reached.");

                    break;
                }

                user.setRole("ADMIN");

                userRepository.save(user);

                adminCount++;

                logger.info(
                    "Administrator account configured successfully.");
            }

            logger.info(
                "Total administrator accounts: {}",
                adminCount);
        };
    }
}