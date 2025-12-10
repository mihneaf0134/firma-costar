package com.proiect.backend.repositories;

import com.proiect.backend.model.UserTypes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserTypesRepository extends JpaRepository<UserTypes, Integer> {
    Optional<UserTypes> findByType(String type);
}