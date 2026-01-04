package com.proiect.backend.config;


import com.proiect.backend.model.UserTypes;
import com.proiect.backend.repositories.UserTypesRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class UserTypeSeed {

    private final UserTypesRepository userTypesRepository;


    public UserTypeSeed(UserTypesRepository userTypesRepository) {
        this.userTypesRepository = userTypesRepository;
    }

    private void seed(Integer id, String type) {
        userTypesRepository.findById(id).orElseGet(() ->
                userTypesRepository.save(new UserTypes(id, type))
        );
    }

    @PostConstruct
    public void seed()
    {

        seed(0,"ADMIN");
        seed(1,"DIRECTOR");
        seed(2,"CONTABIL");


    }


}
