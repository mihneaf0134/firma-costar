package com.proiect.backend.services.Impl;

import com.proiect.backend.auth.PasswGen;
import com.proiect.backend.auth.PasswHash;
import com.proiect.backend.config.JwtUtils;
import com.proiect.backend.converters.UserConverter;
import com.proiect.backend.dto.*;
import com.proiect.backend.model.Company;
import com.proiect.backend.model.User;
import com.proiect.backend.model.UserTypes;
import com.proiect.backend.repositories.CompanyRepository;
import com.proiect.backend.repositories.UserRepository;
import com.proiect.backend.repositories.UserTypesRepository;
import com.proiect.backend.services.EmailService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AuthServiceImpl implements com.proiect.backend.services.AuthService {

    private final UserRepository userRepository;
    private final PasswGen passwGen;
    private final PasswHash passwHash;
    private final CompanyRepository companyRepository;
    private final RestTemplate restTemplate;
    private final UserTypesRepository userTypesRepository;
    private final JwtUtils jwtUtils;
    private final EmailService emailService;

    @Value("${port.tomcat}")
    private String port;

    public AuthServiceImpl(UserRepository userRepository, PasswGen passwGen, PasswHash passwHash, CompanyRepository companyRepository, RestTemplate restTemplate, UserTypesRepository userTypesRepository, JwtUtils jwtUtils, EmailService emailService) {
        this.userRepository = userRepository;
        this.passwGen = passwGen;
        this.passwHash = passwHash;
        this.companyRepository = companyRepository;
        this.restTemplate = restTemplate;
        this.userTypesRepository = userTypesRepository;
        this.jwtUtils = jwtUtils;
        this.emailService = emailService;
    }



    public List<PendingRequestUserDTO> pendingRequestsFetch()
    {

        List<User> PendingUsers = userRepository.findByUsernameIsNull();

        List<PendingRequestUserDTO> pendingRequestUserDTOS = new ArrayList<>();

        for(User u : PendingUsers)
        {
            pendingRequestUserDTOS.add(new PendingRequestUserDTO(u.getEmail(),u.getFirstName(), u.getLastName(),u.getCompany().getName(),u.getType().getType()));
        }

        return pendingRequestUserDTOS;

    }

    public void AcceptDeny(AcceptOrDenyDTO acceptOrDenyDTO)
    {

        if(acceptOrDenyDTO.isOk()) {
            String baseUsername = acceptOrDenyDTO.getEmail().substring(0, acceptOrDenyDTO.getEmail().indexOf("@"));
            User user = userRepository.findByEmail(acceptOrDenyDTO.getEmail()).orElseThrow();

            String normalPassword = passwGen.generatePassword(10);
            String hashedPassword = passwHash.hashPassword(normalPassword);

            String username;
            int maxAttempts = 1000;
            int attempt = 0;

            do {
                int randomNum = (int) (Math.random() * 900) + 100;
                username = baseUsername + randomNum;
                attempt++;
                if (attempt > maxAttempts) {
                    throw new RuntimeException("Unable to generate unique username");
                }
            } while (userRepository.existsByUsername(username));
            
            user.setHashedPass(hashedPassword);
            user.setUsername(username);

            userRepository.save(user);

            String from = "george.cristian.slabu@gmail.com";
            String to = user.getEmail();
            String subject = "Your BizFlowPro Account Has Been Approved";
            String htmlBody = "<p>Your account has been approved. Your username is: " + username + "</p>" +
                    "<p>Your password is: " + normalPassword + "</p>";

            emailService.sendHtmlMail(from, to, subject, htmlBody);

        }
        else {
            userRepository.delete(userRepository.findByUsernameOrEmail(acceptOrDenyDTO.getEmail(),acceptOrDenyDTO.getEmail()));
        }

    }



    @Override
    public String register(UserRegistrationDTO userRegistrationDTO) {

        String normalPassword = passwGen.generatePassword(10);

        String hashedPassword = passwHash.hashPassword(normalPassword);

        User user = new User();


        user.setUsername(null);

        user.setEmail(userRegistrationDTO.getEmail());
        user.setFirstName(userRegistrationDTO.getFirstName());
        user.setLastName(userRegistrationDTO.getLastName());




        Company company = companyRepository.findByName(userRegistrationDTO.getCompanyName().toUpperCase()).orElseGet(() ->

                {

                    Company newCompany = new Company();
                    newCompany.setName(userRegistrationDTO.getCompanyName().toUpperCase());

                    ResponseEntity<Company> response = restTemplate.postForEntity(
                            "http://localhost:"+ port + "/company/",
                            newCompany,
                            Company.class
                    );

                    return response.getBody();

                }
        );

        user.setCompany(company);

        Optional<UserTypes> userTypesOptional= userTypesRepository.findByType(userRegistrationDTO.getRole().toUpperCase());

        user.setType(userTypesOptional.orElseThrow(()-> new RuntimeException("eroare rol")));

        user.setHashedPass(hashedPassword);

        userRepository.save(user);

        return "Registration request submitted successfully.";

    }


    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO)
    {

        try {
            User user = userRepository.findByUsernameOrEmail(loginRequestDTO.getEmail(), loginRequestDTO.getEmail());


            if (!passwHash.checkPassword(loginRequestDTO.getPassword(), user.getHashedPass())) {
                throw new RuntimeException("Invalid Password");
            }


            String token = jwtUtils.generateToken(user.getUsername(), user.getType().getType());

            return new LoginResponseDTO(
                    token,
                    user.getEmail(),
                    user.getUsername(),
                    user.getFirstName(),
                    user.getLastName(),
                    user.getType().getType()
            );

        }catch (Exception e) {
            throw new RuntimeException("User not found");
        }
    }
}

