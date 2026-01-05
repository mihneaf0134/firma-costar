package com.proiect.backend.services.UserService;

import com.proiect.backend.dto.UserDTO.UserUpdateDTO;
import com.proiect.backend.model.User;

import java.util.List;

public interface UserService {

    List<User> getUsers();

    User createUser(User user);

    void deleteUserbyId(Integer id);

    void deleteUserByEmailOrUser(String emailoruser);

    User updateUser(String emailoruser, String oldPassword, UserUpdateDTO userUpdateDTO);

}
