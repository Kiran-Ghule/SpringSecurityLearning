package com.learning.SpringSecurity.Repositories;

import com.fasterxml.jackson.annotation.JacksonAnnotation;
import com.learning.SpringSecurity.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}
