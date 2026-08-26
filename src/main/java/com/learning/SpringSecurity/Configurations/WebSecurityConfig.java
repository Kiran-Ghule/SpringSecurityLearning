package com.learning.SpringSecurity.Configurations;

import com.learning.SpringSecurity.Filters.JwtAuthFilter;
import com.learning.SpringSecurity.Handlers.OAuth2SuccessHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static com.learning.SpringSecurity.Entities.Enums.Roles.ADMIN;

@Configuration
@EnableWebSecurity
@Slf4j
@RequiredArgsConstructor
public class WebSecurityConfig {
    private final JwtAuthFilter jwtAuthFilter;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;

    private static final String[] publicRoutes = {"/MediaPosts/All","/auth/**","/home.html","/auth/signup"};
    @Bean
    public SecurityFilterChain securityChain(HttpSecurity httpSecurity) throws Exception {

            httpSecurity
                    .authorizeHttpRequests(auth-> auth
                            .requestMatchers(publicRoutes).permitAll()
                            .requestMatchers(HttpMethod.GET,"/MediaPosts/**").permitAll()
                            .requestMatchers(HttpMethod.POST,"/MediaPosts").hasRole(ADMIN.name())
                            .anyRequest().authenticated())
                    .csrf(csrfConfig -> csrfConfig.disable())
                    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                    .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                    .oauth2Login(oauth2LoginConfig ->
                            oauth2LoginConfig.failureUrl("/login?error=true")
                                    .successHandler(oAuth2SuccessHandler)
                    );
        log.info("Chain Checked");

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
