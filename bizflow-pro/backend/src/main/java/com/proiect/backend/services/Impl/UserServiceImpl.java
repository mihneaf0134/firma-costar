package com.proiect.backend.services.Impl;

import com.proiect.backend.model.User;
import com.proiect.backend.repositories.UserRepository;
import com.proiect.backend.services.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public List<User> getUsers()
    {
        List<User> Users = userRepository.findAll();

        return Users;
    }

    @Override
    public User createUser(User user)
    {

        return userRepository.save(user);

    }

    @Override
    public void deleteUser(Integer id)
    {
        User user = userRepository.findById(id).orElseThrow();

        userRepository.delete(user);
    }


}
