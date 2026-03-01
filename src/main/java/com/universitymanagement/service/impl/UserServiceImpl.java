package com.universitymanagement.service.impl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.universitymanagement.dto.request.CreateUserRequest;
import com.universitymanagement.dto.request.UpdateUserRequest;
import com.universitymanagement.model.Role;
import com.universitymanagement.model.User;
import com.universitymanagement.repository.RoleRepository;
import com.universitymanagement.repository.UserRepository;
import com.universitymanagement.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public List<User> findStudentUsers() {
        return userRepository.findByRoles_Name("STUDENT");
    }

    @Override
    public List<User> findLecturerUsers() {
        return userRepository.findByRoles_Name("LECTURER");
    }
    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findById(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    // ================= CREATE =================
    @Override
    public User create(CreateUserRequest req) {

        if (userRepository.existsByUsername(req.username)) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(req.username);
        user.setPassword(passwordEncoder.encode(req.password));
        user.setEmail(req.email);
        user.setDisplayName(req.displayName);

        Set<Role> roles = new HashSet<>();

        if (req.roles == null || req.roles.isEmpty()) {
            roles.add(getRole("STUDENT")); // mặc định
        } else {
            for (String r : req.roles) {
                roles.add(getRole(r.toUpperCase()));
            }
        }

        user.setRoles(roles);
        return userRepository.save(user);
    }

    // ================= UPDATE =================
    @Override
    public User update(String username, UpdateUserRequest req) {

        User user = findByUsername(username);

        if (req.email != null) {
            user.setEmail(req.email);
        }

        if (req.displayName != null) {
            user.setDisplayName(req.displayName);
        }

        if (req.password != null && !req.password.isBlank()) {
            user.setPassword(passwordEncoder.encode(req.password));
        }

        if (req.roles != null) {
            Set<Role> roles = new HashSet<>();
            for (String r : req.roles) {
                roles.add(getRole(r.toUpperCase()));
            }
            user.setRoles(roles);
        }

        return userRepository.save(user);
    }

    @Override
    public void delete(String username) {
        userRepository.deleteById(username);
    }

    // ================= HELPER =================
    private Role getRole(String roleName) {
        return roleRepository.findById(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));
    }
    @Override
    public User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return findByUsername(username);
    }

    @Override
    public User updateCurrentUser(UpdateUserRequest req) {

        User user = getCurrentUser();

        if (req.email != null) {
            user.setEmail(req.email);
        }

        if (req.displayName != null) {
            user.setDisplayName(req.displayName);
        }

        if (req.password != null && !req.password.isBlank()) {
            user.setPassword(passwordEncoder.encode(req.password));
        }

        return userRepository.save(user);
    }

}
