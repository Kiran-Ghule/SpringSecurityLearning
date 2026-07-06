package com.learning.SpringSecurity.Services;

import com.learning.SpringSecurity.DTO.LoginDTO;
import com.learning.SpringSecurity.Entities.User;
import com.learning.SpringSecurity.Exceptions.AuthenticationFailedException;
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
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    @Autowired
    private HandlerExceptionResolver handlerExceptionResolver;

    public String getLogin(LoginDTO loginDTO)
    {
        try {

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword()));

            User user = (User) authentication.getPrincipal();

            return jwtService.generateToken(user);
        }
        catch (AuthenticationException ex) {
            throw new AuthenticationFailedException(ex.getLocalizedMessage()) {
            };
        }


    }
}
