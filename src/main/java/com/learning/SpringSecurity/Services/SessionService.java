package com.learning.SpringSecurity.Services;

import com.learning.SpringSecurity.Entities.Sessions;
import com.learning.SpringSecurity.Entities.User;
import com.learning.SpringSecurity.Repositories.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    @Value("${Session.Limit}")
    private Long limit ;

    private final SessionRepository sessionRepository;


    public void generateSession(User user, String refreshToken) {
            List<Sessions> sessions = sessionRepository.findByUser(user);

            if(sessions.size() == limit) {
                sessions.sort(Comparator.comparing(Sessions::getLastRecentlyUsed));
                Sessions session = sessions.get(0);
                sessionRepository.delete(session);
            }

            Sessions session = Sessions.builder()
                    .user(user)
                    .refershToken(refreshToken)
                    .LastRecentlyUsed(LocalDateTime.now())
                    .build();

            sessionRepository.save(session);
    }

    public void validateSession(String refreshToken) {
            Sessions sessions = sessionRepository.findByRefershToken(refreshToken)
                    .orElseThrow(()-> new SessionAuthenticationException("Invalid Session"));

            sessions.setLastRecentlyUsed(LocalDateTime.now());
            sessionRepository.save(sessions);

    }
}
