package com.proiect.backend.services;

import com.proiect.backend.dto.LoginRequestDTO;
import com.proiect.backend.dto.UserRegistrationDTO;

public interface AuthService {

    String register(UserRegistrationDTO userRegistrationDTO);
    String login(LoginRequestDTO loginRequestDTO);
}
