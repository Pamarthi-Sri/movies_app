package com.srgec.movies_app.config;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.lang.Collections;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    // this filter will run for every request
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        // Browser/Postman nundi vachina request lo Authorization header ni read
        // chestundi.
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            // Na work ayipoyindi. Next filter/controller ki request pampu.
            filterChain.doFilter(request, response);
            return;
        }

        // we are extracting the email from the token
        String token = authHeader.substring(7);
        // Validate the token and set authentication in the context
        String email = jwtService.extractEmail(token);
    
        System.out.println("email: " + email);

        // creating object of user obj autherntication token
        // a way of telling the spring context that the user / request is authenticated
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(email, null, Collections.emptyList());
        // null because we can't give password here then it stores in db
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);//calling  the whole filter
    }
}