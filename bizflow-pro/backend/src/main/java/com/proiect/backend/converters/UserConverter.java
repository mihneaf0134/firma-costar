package com.proiect.backend.converters;

import com.proiect.backend.dto.UserDTO.UserDTO;
import com.proiect.backend.dto.AuthDTO.UserRegistrationDTO;
import com.proiect.backend.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserConverter {
    public UserDTO toDTO(User user) {
        if (user == null) return null;

        return new UserDTO(
                user.getId(),
                user.getEmail(),
                user.getUsername(),
                user.getFirstName(),
                user.getLastName(),
                user.getType() != null ? user.getType().getType() : null,
                user.getCompany() != null ? user.getCompany().getName() : null,
                user.getCreatedAt()
        );
    }
    public User toEntity(UserRegistrationDTO dto) {
        if (dto == null) return null;

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        return user;
    }
}