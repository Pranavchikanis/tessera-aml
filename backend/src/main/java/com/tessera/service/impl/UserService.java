package com.tessera.service.impl;

import com.tessera.dto.SystemUserDTO;
import com.tessera.dto.UserCreateRequest;
import com.tessera.dto.UserUpdateRequest;
import com.tessera.entity.SystemUser;
import com.tessera.repository.SystemUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final SystemUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<SystemUserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public SystemUserDTO createUser(UserCreateRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }
        
        SystemUser user = new SystemUser();
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setIsActive(true);
        user.setFailedLoginAttempts(0);
        
        user = userRepository.save(user);
        return mapToDTO(user);
    }

    @Transactional
    public Optional<SystemUserDTO> updateUser(Long id, UserUpdateRequest request) {
        return userRepository.findById(id).map(user -> {
            user.setRole(request.getRole());
            user.setIsActive(request.getIsActive());
            user = userRepository.save(user);
            return mapToDTO(user);
        });
    }

    private SystemUserDTO mapToDTO(SystemUser user) {
        return SystemUserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .isActive(user.getIsActive())
                .failedLoginAttempts(user.getFailedLoginAttempts())
                .lockoutTime(user.getLockoutTime())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
