package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemUserDTO {
    private Long id;
    private String email;
    private String role;
    private Boolean isActive;
    private Integer failedLoginAttempts;
    private LocalDateTime lockoutTime;
    private LocalDateTime createdAt;
}
