package com.proiect.backend.services.UserService;

import com.proiect.backend.dto.AuthDTO.UserRegistrationDTO;
import com.proiect.backend.dto.UserDTO.UserDTO;
import com.proiect.backend.dto.UserDTO.UserUpdateDTO;
import java.util.List;

public interface UserService {

    List<UserDTO> getUsers();

    UserDTO createUser(UserRegistrationDTO dto);

    UserDTO updateUser(String emailoruser, String oldPassword, UserUpdateDTO userUpdateDTO);

    void deleteUserbyId(Integer id);

    void deleteUserByEmailOrUser(String emailoruser);
}