package com.proiect.backend.Controllers;


import com.proiect.backend.Model.User;
import com.proiect.backend.Repositories.UserRepository;
import com.proiect.backend.Services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("")
    public ResponseEntity<List<User>> getUsers()
    {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.getUsers());
    }

    @PostMapping("")
    public ResponseEntity<User> createUser(@RequestBody User user)
    {

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id)
    {
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }


}
