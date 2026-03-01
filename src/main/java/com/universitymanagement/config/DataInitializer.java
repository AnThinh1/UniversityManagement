package com.universitymanagement.config;

import com.universitymanagement.model.Role;
import com.universitymanagement.model.RoleName;
import com.universitymanagement.model.User;
import com.universitymanagement.repository.RoleRepository;
import com.universitymanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            RoleRepository roleRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            System.out.println("🔥 DataInitializer STARTED");

            // =======================
            // 1️⃣ Seed ROLES
            // =======================
            for (RoleName roleName : RoleName.values()) {

                Optional<Role> roleOpt = roleRepository.findById(roleName.name());

                if (roleOpt.isEmpty()) {
                    Role role = new Role();
                    role.setName(roleName.name());
                    roleRepository.save(role);

                    System.out.println("✅ Created role: " + roleName.name());
                }
            }

            // =======================
            // 2️⃣ Seed USERS
            // =======================
            createUserIfNotExists(
                    "admin0",
                    "admin@university.com",
                    "System Admin",
                    RoleName.ADMIN,
                    userRepository,
                    roleRepository,
                    passwordEncoder
            );

            createUserIfNotExists(
                    "staff0",
                    "staff@university.com",
                    "Staff User",
                    RoleName.STAFF,
                    userRepository,
                    roleRepository,
                    passwordEncoder
            );

            createUserIfNotExists(
                    "lecturer0",
                    "lecturer@university.com",
                    "Lecturer User",
                    RoleName.LECTURER,
                    userRepository,
                    roleRepository,
                    passwordEncoder
            );

            createUserIfNotExists(
                    "student0",
                    "student@university.com",
                    "Student User",
                    RoleName.STUDENT,
                    userRepository,
                    roleRepository,
                    passwordEncoder
            );

            System.out.println("🔥 DataInitializer FINISHED");
        };
    }

    // =======================
    // Helper method
    // =======================
    private void createUserIfNotExists(
            String username,
            String email,
            String displayName,
            RoleName roleName,
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder
    ) {

        if (userRepository.existsById(username)) {
            System.out.println("ℹ️ User already exists: " + username);
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode("123456"));
        user.setEmail(email);
        user.setDisplayName(displayName);

        Role role = roleRepository.findById(roleName.name())
                .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));

        user.getRoles().add(role);

        userRepository.save(user);

        System.out.println("✅ Created user: " + username);
    }
}
