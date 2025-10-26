// Purpose: DTO for receiving registration request data (username and password) with validation. Uses @Builder, @AllArgsConstructor, and @NoArgsConstructor for object construction.
package com.example.authsystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    @NotBlank
    private String username;

    @NotBlank
    private String password;
}