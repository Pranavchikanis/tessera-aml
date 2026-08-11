package com.tessera.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserUpdateRequest {
    @NotBlank(message = "Role is required")
    private String role;
    
    @NotNull(message = "Active status is required")
    private Boolean isActive;
}
