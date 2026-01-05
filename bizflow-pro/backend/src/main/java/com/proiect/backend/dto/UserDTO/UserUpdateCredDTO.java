package com.proiect.backend.dto.UserDTO;

import lombok.Data;

@Data
public class UserUpdateCredDTO {

    private String email;
    private String oldPassword;
    private UserUpdateDTO userUpdateDTO;

}
