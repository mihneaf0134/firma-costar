package com.proiect.backend.controllers;

import com.proiect.backend.dto.UserRegistrationDTO;
import com.proiect.backend.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserRegistrationDTO dto)
    {
        String password = authService.register(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(password);
    }


}
