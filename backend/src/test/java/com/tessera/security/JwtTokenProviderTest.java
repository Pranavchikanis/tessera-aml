package com.tessera.security;

import com.tessera.entity.SystemUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtTokenProviderTest {

    private JwtTokenProvider jwtTokenProvider;

    @BeforeEach
    void setUp() {
        jwtTokenProvider = new JwtTokenProvider();
        ReflectionTestUtils.setField(jwtTokenProvider, "jwtSecret", "VGVzc2VyYVNlY3JldEtleUZvckpXVFRva2VuR2VuZXJhdGlvbjEyMw==");
        ReflectionTestUtils.setField(jwtTokenProvider, "jwtExpirationMs", 1800000); // 30 minutes
    }

    @Test
    void testGenerateAndValidateToken() {
        SystemUser user = new SystemUser();
        user.setEmail("admin@tessera.com");
        user.setRole("ROLE_ADMIN");
        user.setPasswordHash("hashedpassword");
        user.setIsActive(true);

        CustomUserDetails userDetails = new CustomUserDetails(user);
        Authentication auth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

        String token = jwtTokenProvider.generateToken(auth);
        assertNotNull(token);
        
        boolean isValid = jwtTokenProvider.validateJwtToken(token);
        assertTrue(isValid);
        
        String username = jwtTokenProvider.getUsernameFromJwtToken(token);
        assertEquals("admin@tessera.com", username);
    }
}
