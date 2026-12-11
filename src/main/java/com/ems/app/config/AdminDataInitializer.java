package com.ems.app.config;

import com.ems.app.entity.Role;
import com.ems.app.entity.User;
import com.ems.app.repository.RoleRepository;
import com.ems.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
@Slf4j
public class AdminDataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username:admin}")
    private String username;

    @Value("${app.admin.password:}")
    private String password;

    @Override
    @Transactional
    public void run(String... args) {

        createRoles();

        if (userRepository.findByUsername(username).isPresent()) {
            log.info("Initial admin user already exists.");
            return;
        }

        if (password == null || password.isBlank()) {
            log.warn("Admin user not created. Configure EMS_ADMIN_PASSWORD.");
            return;
        }

        Role superAdminRole = roleRepository.findByName("SUPER_ADMIN")
                .orElseThrow(() -> new IllegalStateException(
                        "SUPER_ADMIN role not found"));

        User admin = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .enabled(true)
                .roles(Set.of(superAdminRole))
                .build();

        userRepository.save(admin);

        log.info("Initial SUPER_ADMIN user created successfully.");
    }

    private void createRoles() {

        List<String> roles = List.of(
                "SUPER_ADMIN",
                "HR",
                "MANAGER",
                "EMPLOYEE"
        );

        for (String roleName : roles) {

            if (roleRepository.findByName(roleName).isEmpty()) {

                roleRepository.save(
                        Role.builder()
                                .name(roleName)
                                .build()
                );

                log.info("Created role: {}", roleName);
            }
        }
    }
}
