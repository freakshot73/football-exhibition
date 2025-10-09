package com.example.football_exhibition.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class UserRequest {
    @NotBlank @Size(min=3,max=50) private String username;
    @NotBlank @Size(min=6,max=100) private String password;
    @Pattern(regexp="^(USER|ADMIN)$") private String role = "USER";
    @Email private String email;
    @Size(max=50) private String firstName, lastName;
    private boolean enabled = true;
}
