package com.proiect.backend.controllers;

import com.proiect.backend.dto.AuthDTO.UserRegistrationDTO;
import com.proiect.backend.dto.UserDTO.UserDTO;
import com.proiect.backend.dto.UserDTO.UserUpdateCredDTO;
import com.proiect.backend.services.UserService.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping
    public ResponseEntity<List<UserDTO>> getUsers() {
        return ResponseEntity.ok(userService.getUsers());
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody UserRegistrationDTO userDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.createUser(userDto));
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PatchMapping
    public ResponseEntity<UserDTO> updateUser(@RequestBody UserUpdateCredDTO userUpdateCredDTO) {
        return ResponseEntity.ok(userService.updateUser(
                userUpdateCredDTO.getEmail(),
                userUpdateCredDTO.getOldPassword(),
                userUpdateCredDTO.getUserUpdateDTO()
        ));
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteUserbyId(id);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping
    public ResponseEntity<Void> deleteUserByNameOrEmail(@RequestBody String emailOrUser) {
        userService.deleteUserByEmailOrUser(emailOrUser);
        return ResponseEntity.ok().build();
    }
}