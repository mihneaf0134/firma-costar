package com.proiect.backend.dto.AuthDTO;

import lombok.Data;

@Data
public class UserRegistrationDTO {
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String companyName;
    private String role;
}
