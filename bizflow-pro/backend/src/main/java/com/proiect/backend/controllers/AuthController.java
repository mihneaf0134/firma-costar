package com.proiect.backend.controllers;

import com.proiect.backend.dto.AuthDTO.*;
import com.proiect.backend.services.AuthService.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    //@PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/pending-requests")
    public ResponseEntity<List<PendingRequestUserDTO>> pendingGET()
    {

        return ResponseEntity.ok(authService.pendingRequestsFetch());

    }

    //@PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("/accept_or_deny")
    public ResponseEntity<?> acceptordeny(@RequestBody AcceptOrDenyDTO acceptOrDenyDTO)
    {

        authService.AcceptDeny(acceptOrDenyDTO);

        return ResponseEntity.ok().build();

    }


    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserRegistrationDTO dto)
    {
        String password = authService.register(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(password);
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        //try {
            LoginResponseDTO token = authService.login(request);
            return ResponseEntity.ok(token);
        //} catch (RuntimeException e) {
          //  return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        //}
    }

}
