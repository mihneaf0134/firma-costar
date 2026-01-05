package com.proiect.backend.dto.AuthDTO;

import lombok.Data;

@Data
public class PendingRequestUserDTO {

    private String email;
    private String firstName;
    private String lastName;
    private String companyName;
    private String role;

    public PendingRequestUserDTO(String email, String firstName, String lastName, String companyName, String type) {

        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.companyName = companyName;
        this.role = type;
    }
}
