package com.tessera.config;

import com.tessera.entity.SystemUser;
import com.tessera.repository.SystemUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private final SystemUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (userRepository.findByEmail("admin@tessera.com").isEmpty()) {
            SystemUser adminUser = SystemUser.builder()
                    .email("admin@tessera.com")
                    .passwordHash(passwordEncoder.encode("admin123"))
                    .role("ROLE_ADMIN")
                    .isActive(true)
                    .failedLoginAttempts(0)
                    .build();

            userRepository.save(adminUser);
            System.out.println("Admin user seeded: admin@tessera.com / admin123");
        }
    }
}
