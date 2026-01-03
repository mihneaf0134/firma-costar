package com.proiect.backend.services;

import com.proiect.backend.dto.LoginRequestDTO;
import com.proiect.backend.dto.LoginResponseDTO;
import com.proiect.backend.dto.UserRegistrationDTO;

public interface AuthService {

    String register(UserRegistrationDTO userRegistrationDTO);
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
}
