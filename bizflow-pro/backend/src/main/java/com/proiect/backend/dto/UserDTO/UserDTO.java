package com.proiect.backend.dto.UserDTO;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    private Integer id;
    private String email;
    private String username;
    private String firstName;
    private String lastName;
    private String role;
    private String companyName;
    private LocalDateTime createdAt;
}