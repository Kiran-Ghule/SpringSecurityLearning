package com.learning.SpringSecurity.Handlers;

import com.learning.SpringSecurity.Entities.User;
import com.learning.SpringSecurity.Services.JwtService;
import com.learning.SpringSecurity.Services.SessionService;
import com.learning.SpringSecurity.Services.UserService;
import io.jsonwebtoken.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtService jwtService;
    private final UserService userService;
    private final SessionService sessionService;

    @Value("${deploy.env}")
    private  String env;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Authentication authentication) throws  ServletException, java.io.IOException {

        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;
        DefaultOAuth2User auth2User=(DefaultOAuth2User) token.getPrincipal();
        String email=auth2User.getAttribute("email");

        User user = userService.getUserByEmail(email);

        if(user==null){
            User newUser=User.builder()
                    .email(email)
                    .name(auth2User.getName())
                    .build();
            user=userService.save(newUser);
        }

        String accessToken= jwtService.generateAccessToken(user);
        String refreshToken= jwtService.generateRefreshToken(user);
        sessionService.generateSession(user,accessToken);

        Cookie cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setSecure("production".equals(env));
        httpServletResponse.addCookie(cookie);
        String frontEndUrl="http://localhost:8080/home.html?token="+accessToken;

        httpServletResponse.sendRedirect(frontEndUrl);

    }
}
