package org.yildirimog.springsec.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Username is required")
        String username,
        @NotBlank(message = "Password is required")
        @Size(min = 6,message = "Password must be at least 6 character")
        String password,
        @NotBlank(message = "Email is required")
        @Email
        String email
) {
}
