package com.tessera.controller;

import com.tessera.dto.LoginRequest;
import com.tessera.dto.LoginResponse;
import com.tessera.security.CustomUserDetails;
import com.tessera.security.JwtTokenProvider;
import com.tessera.entity.SystemUser;
import com.tessera.repository.SystemUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final SystemUserRepository systemUserRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        SystemUser user = systemUserRepository.findByEmail(loginRequest.getEmail()).orElse(null);
        
        if (user != null && !user.getIsActive()) {
            if (user.getLockoutTime() != null && java.time.LocalDateTime.now().isAfter(user.getLockoutTime())) {
                user.setIsActive(true);
                user.setFailedLoginAttempts(0);
                user.setLockoutTime(null);
                systemUserRepository.save(user);
            } else {
                return ResponseEntity.status(401).body("Account is locked. Try again later.");
            }
        }

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtTokenProvider.generateToken(authentication);

            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            String role = userDetails.getAuthorities().stream()
                    .findFirst()
                    .map(GrantedAuthority::getAuthority)
                    .orElse("ROLE_USER");

            if (user != null) {
                user.setFailedLoginAttempts(0);
                user.setIsActive(true);
                user.setLockoutTime(null);
                systemUserRepository.save(user);
            }

            return ResponseEntity.ok(new LoginResponse(jwt, userDetails.getUsername(), role));
        } catch (org.springframework.security.core.AuthenticationException e) {
            if (user != null) {
                user.setFailedLoginAttempts(user.getFailedLoginAttempts() + 1);
                if (user.getFailedLoginAttempts() >= 5) {
                    user.setIsActive(false);
                    user.setLockoutTime(java.time.LocalDateTime.now().plusMinutes(30));
                }
                systemUserRepository.save(user);
            }
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken() {
        // Simple placeholder for refresh logic, could issue a new token based on existing context
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String jwt = jwtTokenProvider.generateToken(authentication);
        return ResponseEntity.ok(new LoginResponse(jwt, authentication.getName(), "ROLE_ADMIN")); // Mocked response
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        // Stateless JWT logout is handled client-side by dropping the token.
        // We just return OK.
        return ResponseEntity.ok().build();
    }
}
