package com.proiect.backend.services;

import com.proiect.backend.model.User;

import java.util.List;

public interface UserService {

    List<User> getUsers();

    User createUser(User user);

    void deleteUser(Integer id);
}
