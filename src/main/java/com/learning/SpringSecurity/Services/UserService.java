package com.learning.SpringSecurity.Services;

import com.learning.SpringSecurity.DTO.SignUpDTO;
import com.learning.SpringSecurity.DTO.UserDTO;
import com.learning.SpringSecurity.Entities.User;
import com.learning.SpringSecurity.Exceptions.AuthenticationFailedException;
import com.learning.SpringSecurity.Exceptions.ResourceNotFoundException;
import com.learning.SpringSecurity.Repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElseThrow(()-> new ResourceNotFoundException("User not found with email: "+username));
    }

    public SignUpDTO signup(SignUpDTO signUpDTO) {
        Optional<User> user = userRepository.findByEmail(signUpDTO.getEmail());
        if (user.isPresent()) {
            throw new AuthenticationFailedException("User with email: "+signUpDTO.getEmail()+" already exists");
        }

        User user1= modelMapper.map(signUpDTO, User.class);

        user1.setPassword(passwordEncoder.encode(signUpDTO.getPassword()));
        User user2=userRepository.save(user1);

        return modelMapper.map(user2,SignUpDTO.class);
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public User save(User user)
    {
        return userRepository.save(user);
    }

    public User findUserById(Long userId)
    {
        User user=userRepository.findById(userId).
                orElseThrow(
                        ()-> new BadCredentialsException("Exception :User not found with id: "+userId)
                );

        return user;
    }
}
