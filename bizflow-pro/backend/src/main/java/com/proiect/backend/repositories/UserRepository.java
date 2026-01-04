package com.proiect.backend.repositories;


import com.proiect.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    User findByUsername(String username);

    boolean existsByUsername(String username);

    User findByUsernameOrEmail(String email, String username);

    List<User> findByUsernameIsNull();

}
