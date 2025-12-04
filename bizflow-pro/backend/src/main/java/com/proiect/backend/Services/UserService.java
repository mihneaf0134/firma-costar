package com.proiect.backend.Services;

import com.proiect.backend.Model.User;
import com.proiect.backend.Repositories.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface UserService {

    List<User> getUsers();

    User createUser(User user);

    void deleteUser(Integer id);
}
