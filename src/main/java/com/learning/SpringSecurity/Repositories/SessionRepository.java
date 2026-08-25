package com.learning.SpringSecurity.Repositories;

import com.learning.SpringSecurity.Entities.Sessions;
import com.learning.SpringSecurity.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Sessions, Long> {

    public List<Sessions> findByUser(User user);

    Optional<Sessions> findByRefershToken(String refreshToken);
}
