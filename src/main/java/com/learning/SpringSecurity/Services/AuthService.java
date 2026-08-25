package com.learning.SpringSecurity.Services;

import com.learning.SpringSecurity.DTO.LoginDTO;
import com.learning.SpringSecurity.DTO.LoginResponseDTO;
import com.learning.SpringSecurity.Entities.User;
import com.learning.SpringSecurity.Exceptions.AuthenticationFailedException;
import com.learning.SpringSecurity.Repositories.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerExceptionResolver;

@Service
@RequiredArgsConstructor

public class AuthService {
    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final SessionService sessionService;
    private final HandlerExceptionResolver handlerExceptionResolver;

    public LoginResponseDTO getLogin(LoginDTO loginDTO)
    {
        try {

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword()));

            User user = (User) authentication.getPrincipal();

            String accessToken= jwtService.generateAccessToken(user);
            String refreshToken= jwtService.generateRefreshToken(user);
            sessionService.generateSession(user,refreshToken);


            return new LoginResponseDTO(user.getId(),accessToken,refreshToken);
        }
        catch (AuthenticationException ex) {
            throw new AuthenticationFailedException(ex.getLocalizedMessage()) {
            };
        }


    }

    public LoginResponseDTO refreshToken(String refreshToken) {
        Long userId = jwtService.getUserId(refreshToken);
        User user = userService.findUserById(userId);
        sessionService.validateSession(refreshToken);

        String accessToken= jwtService.generateAccessToken(user);
        return new LoginResponseDTO(user.getId(),accessToken,refreshToken);
    }
}
