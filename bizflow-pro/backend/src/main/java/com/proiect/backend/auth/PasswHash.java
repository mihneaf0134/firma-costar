package com.proiect.backend.auth;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class PasswHash {

    public String hashPassword(String normalPassword) {
        return BCrypt.hashpw(normalPassword, BCrypt.gensalt());
    }

    public boolean checkPassword(String normalPassword, String hashedPassword) {
        return BCrypt.checkpw(normalPassword, hashedPassword);
    }

}
