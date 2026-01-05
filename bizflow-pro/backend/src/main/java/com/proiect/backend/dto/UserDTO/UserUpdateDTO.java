package com.proiect.backend.dto.UserDTO;


import lombok.Data;

@Data
public class UserUpdateDTO {

    private String newUsername;
    private String newEmail;
    private String newPassword;
    private String newCompany;

}
