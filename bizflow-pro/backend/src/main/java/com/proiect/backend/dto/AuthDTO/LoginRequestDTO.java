package com.proiect.backend.dto.AuthDTO;

import lombok.Data;

@Data
public class LoginRequestDTO {
    private String email;
    private String password;
}