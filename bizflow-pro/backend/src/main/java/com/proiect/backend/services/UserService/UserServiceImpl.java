package com.proiect.backend.services.UserService;

import com.proiect.backend.auth.PasswGen;
import com.proiect.backend.auth.PasswHash;
import com.proiect.backend.dto.UserDTO.UserUpdateDTO;
import com.proiect.backend.model.User;
import com.proiect.backend.repositories.CompanyRepository;
import com.proiect.backend.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;
    private final PasswHash passwHash;
    private final PasswGen passwGen;
    private final CompanyRepository companyRepository;

    public UserServiceImpl(UserRepository userRepository, PasswHash passwHash, PasswGen passwGen, CompanyRepository companyRepository) {
        this.userRepository = userRepository;
        this.passwHash = passwHash;
        this.passwGen = passwGen;
        this.companyRepository = companyRepository;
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
    public void deleteUserbyId(Integer id)
    {
        User user = userRepository.findById(id).orElseThrow();

        userRepository.delete(user);
    }

    @Override
    public void deleteUserByEmailOrUser(String emailoruser) {

        User user = userRepository.findByUsernameOrEmail(emailoruser, emailoruser);


        try {
            userRepository.delete(user);
        } catch (RuntimeException e) {
            throw new RuntimeException("EROARE DELETE");
        }

    }

    @Override
    public User updateUser(String emailoruser, String oldPassword, UserUpdateDTO userUpdateDTO) {

        User user = userRepository.findByUsernameOrEmail(emailoruser,emailoruser);

        if(userUpdateDTO.getNewPassword() != null)
        {
            if(passwHash.checkPassword(oldPassword,user.getHashedPass()))
            {
                user.setHashedPass(passwHash.hashPassword(userUpdateDTO.getNewPassword()));
            }
            else {
                throw new RuntimeException("Old Password is not your current password!");
            }
        }
        if(userUpdateDTO.getNewUsername() != null)
        {
            if(userRepository.existsByUsername(userUpdateDTO.getNewUsername()))
            {
                throw new RuntimeException("That username already exists! Choose something else...");
            }
            else {
                user.setUsername(userUpdateDTO.getNewUsername());
            }
        }
        if(userUpdateDTO.getNewCompany() != null)
        {
            if(companyRepository.existsByName(userUpdateDTO.getNewCompany()))
            {
                user.setCompany(companyRepository.findByName(userUpdateDTO.getNewCompany()).orElseThrow());
            }
            else {
                throw new RuntimeException("Compania respectiva nu exista!");
            }
        }

        return userRepository.save(user);

    }


}
