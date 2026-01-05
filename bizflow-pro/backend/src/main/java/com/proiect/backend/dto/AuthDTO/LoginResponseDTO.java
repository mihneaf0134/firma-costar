package com.proiect.backend.dto.AuthDTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {
    private String token;
    private String email;
    private String username;
    private String firstName;
    private String lastName;
    private String role;
}