package com.proiect.backend.controllers;


import com.proiect.backend.dto.UserDTO.UserUpdateCredDTO;
import com.proiect.backend.dto.UserDTO.UserUpdateDTO;
import com.proiect.backend.model.User;
import com.proiect.backend.services.UserService.UserService;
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

    //@PreAuthorize("hasRole('ADMIN')")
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

    @PatchMapping("")
    public ResponseEntity<User> updateUser(@RequestBody UserUpdateCredDTO userUpdateCredDTO)
    {


        return ResponseEntity.ok(userService.updateUser(userUpdateCredDTO.getEmail(),userUpdateCredDTO.getOldPassword(),userUpdateCredDTO.getUserUpdateDTO()));

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id)
    {
        userService.deleteUserbyId(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @DeleteMapping("")
    public ResponseEntity<?> deleteUserByNameOrEmail(@RequestBody String emailoruser)
    {
        userService.deleteUserByEmailOrUser(emailoruser);
        return ResponseEntity.ok().build();
    }


}
