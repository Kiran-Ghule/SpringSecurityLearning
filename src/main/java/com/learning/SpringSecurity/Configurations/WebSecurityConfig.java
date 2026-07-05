package com.learning.SpringSecurity.Configurations;

import com.learning.SpringSecurity.Filters.JwtAuthFilter;
import com.learning.SpringSecurity.Services.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class WebSecurityConfig {
    private final JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityChain(HttpSecurity httpSecurity) throws Exception {
            httpSecurity
                    .authorizeHttpRequests(auth-> auth
                            .requestMatchers("/MediaPosts/All","/auth/signup","/auth/login").permitAll()
                            //.requestMatchers("/MediaPosts/**").hasRole("ADMIN")
                            .anyRequest().authenticated())
                    .csrf(csrfConfig -> csrfConfig.disable())
                    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                    .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

            //        .formLogin(Customizer.withDefaults());
         return  httpSecurity.build();
    }

//    @Bean
//    public UserDetailsService MyInMemoryUserDetailsManager() {
//        UserDetails Normaluser= User.withUsername("TheK")
//                .password(passwordEncoder().encode("TheK23"))
//                .roles("USER")
//                .build();
//
//        UserDetails adminUser= User.withUsername("admin")
//                .password(passwordEncoder().encode("pass"))
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(adminUser,Normaluser);
//    }



    @Bean
    public AuthenticationManager authenticationManagerBean(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}
