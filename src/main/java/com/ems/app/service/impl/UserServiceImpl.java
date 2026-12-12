package com.ems.app.service.impl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ems.app.dto.UpdateUserRolesRequestDto;
import com.ems.app.dto.UpdateUserStatusRequestDto;
import com.ems.app.dto.UserRequestDto;
import com.ems.app.dto.UserResponseDto;
import com.ems.app.entity.Role;
import com.ems.app.entity.User;
import com.ems.app.exception.DuplicateResourceException;
import com.ems.app.exception.ResourceNotFoundException;
import com.ems.app.repository.RoleRepository;
import com.ems.app.repository.UserRepository;
import com.ems.app.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserResponseDto createUser(UserRequestDto request) {

        log.info("Creating user with username: {}", request.getUsername());

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException(
                    "Username already exists: " + request.getUsername());
        }

        Set<Role> roles = request.getRoles().stream()
                .map(roleName -> roleRepository.findByName(roleName)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Role not found: " + roleName)))
                .collect(Collectors.toSet());

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .enabled(true)
                .roles(roles)
                .build();

        User savedUser = userRepository.save(user);

        log.info("User created successfully with ID: {}", savedUser.getId());

        return mapToResponse(savedUser);
    }

    private UserResponseDto mapToResponse(User user) {

        return UserResponseDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .enabled(user.getEnabled())
                .roles(user.getRoles().stream()
                        .map(Role::getName)
                        .collect(Collectors.toSet()))
                .build();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDto> getAllUsers() {

        log.info("Fetching all users");

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public UserResponseDto updateUserRoles(
            Long userId,
            UpdateUserRolesRequestDto request) {

        log.info("Updating roles for user ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + userId));

        Set<Role> roles = request.getRoles().stream()
                .map(roleName -> roleRepository.findByName(roleName)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Role not found: " + roleName)))
                .collect(Collectors.toSet());

        user.setRoles(roles);

        User updatedUser = userRepository.save(user);

        log.info("Roles updated successfully for user ID: {}", userId);

        return mapToResponse(updatedUser);
    }

    @Override
    @Transactional
    public UserResponseDto updateUserStatus(
            Long userId,
            UpdateUserStatusRequestDto request) {

        log.info("Updating account status for user ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + userId));

        user.setEnabled(request.getEnabled());

        User updatedUser = userRepository.save(user);

        log.info("Account status updated successfully for user ID: {}", userId);

        return mapToResponse(updatedUser);
    }
}
