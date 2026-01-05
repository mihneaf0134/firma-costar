package com.proiect.backend.services.UserService; // Sau package ...services.UserService; verifică structura ta

import com.proiect.backend.auth.PasswGen;
import com.proiect.backend.auth.PasswHash;
import com.proiect.backend.converters.UserConverter;
import com.proiect.backend.dto.AuthDTO.UserRegistrationDTO;
import com.proiect.backend.dto.UserDTO.UserDTO;
import com.proiect.backend.dto.UserDTO.UserUpdateDTO;
import com.proiect.backend.model.User;
import com.proiect.backend.repositories.CompanyRepository;
import com.proiect.backend.repositories.UserRepository;
import com.proiect.backend.services.UserService.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswHash passwHash;
    private final PasswGen passwGen;
    private final CompanyRepository companyRepository;
    private final UserConverter userConverter;

    @Override
    public List<UserDTO> getUsers() {
        return userRepository.findAll().stream()
                .map(userConverter::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO createUser(UserRegistrationDTO dto) {
        User user = userConverter.toEntity(dto);

        String rawPassword = (dto.getPassword() != null && !dto.getPassword().isEmpty())
                ? dto.getPassword()
                : passwGen.generatePassword(10);

        user.setHashedPass(passwHash.hashPassword(rawPassword));

        User savedUser = userRepository.save(user);

        return userConverter.toDTO(savedUser);
    }

    @Override
    public void deleteUserbyId(Integer id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }

    @Override
    public void deleteUserByEmailOrUser(String emailoruser) {
        User user = userRepository.findByUsernameOrEmail(emailoruser, emailoruser);
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        userRepository.delete(user);
    }

    @Override
    public UserDTO updateUser(String emailoruser, String oldPassword, UserUpdateDTO userUpdateDTO) {

        User user = userRepository.findByUsernameOrEmail(emailoruser, emailoruser);
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        if (userUpdateDTO.getNewPassword() != null && !userUpdateDTO.getNewPassword().isEmpty()) {
            if (passwHash.checkPassword(oldPassword, user.getHashedPass())) {
                user.setHashedPass(passwHash.hashPassword(userUpdateDTO.getNewPassword()));
            } else {
                throw new RuntimeException("Old Password is not your current password!");
            }
        }

        if (userUpdateDTO.getNewUsername() != null && !userUpdateDTO.getNewUsername().isEmpty()) {
            if (userRepository.existsByUsername(userUpdateDTO.getNewUsername())) {
                throw new RuntimeException("That username already exists! Choose something else...");
            } else {
                user.setUsername(userUpdateDTO.getNewUsername());
            }
        }

        if (userUpdateDTO.getNewCompany() != null && !userUpdateDTO.getNewCompany().isEmpty()) {
            user.setCompany(companyRepository.findByName(userUpdateDTO.getNewCompany())
                    .orElseThrow(() -> new RuntimeException("Compania respectiva nu exista!")));
        }

        User savedUser = userRepository.save(user);
        return userConverter.toDTO(savedUser);
    }
}