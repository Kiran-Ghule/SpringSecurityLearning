package com.learning.SpringSecurity.Filters;

import com.learning.SpringSecurity.Entities.User;
import com.learning.SpringSecurity.Services.JwtService;
import com.learning.SpringSecurity.Services.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthFilter  extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserService userService;
    @Autowired
    private HandlerExceptionResolver handlerExceptionResolver;



    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


            final String requestTokenHeader = request.getHeader("Authorization");
            log.info(requestTokenHeader);
            if (requestTokenHeader == null || !requestTokenHeader.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
                return;
            }
            try{

            String token = requestTokenHeader.split("Bearer ")[1];

            Long userId = jwtService.getUserId(token);

            if (userId != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                log.info("Found User :"+userId.toString());

                User user = userService.findUserById(userId);
                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                log.info(authenticationToken.toString());
            }

            filterChain.doFilter(request, response);
        }
        catch (AuthenticationException ex) {
            log.info("Error Hits");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("Invalid Token");
            return;
        }
        catch (Exception ex) {
            log.info("Error Hits");
            handlerExceptionResolver.resolveException(request, response, null, ex);

        }

    }
}
