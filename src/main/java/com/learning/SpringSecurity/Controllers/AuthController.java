package com.learning.SpringSecurity.Controllers;

import com.learning.SpringSecurity.DTO.LoginDTO;
import com.learning.SpringSecurity.DTO.SignUpDTO;
import com.learning.SpringSecurity.DTO.UserDTO;
import com.learning.SpringSecurity.Services.AuthService;
import com.learning.SpringSecurity.Services.JwtService;
import com.learning.SpringSecurity.Services.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signup(@RequestBody SignUpDTO signUpDTO) {
        return ResponseEntity.ok(userService.signup(signUpDTO));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO loginDTO, HttpServletResponse response) {
        String token=authService.getLogin(loginDTO);
        Cookie cookie = new Cookie("token", token);
        System.out.println("Controller hits");
        response.addCookie(cookie);
        return ResponseEntity.ok(token);
    }

}
