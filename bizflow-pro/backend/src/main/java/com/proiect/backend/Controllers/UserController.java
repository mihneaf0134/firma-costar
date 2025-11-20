package com.proiect.backend.Controllers;


import com.proiect.backend.Model.User;
import com.proiect.backend.Repositories.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getUsers()
    {
        List<User> Users = userRepository.findAll();

        return Users;
    }

    @PostMapping("/{id}")
    public User createUser(@PathVariable int id, @RequestBody User user)
    {

        return userRepository.save(user);

    }


}
