package com.srgec.movies_app.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.srgec.movies_app.config.JwtService;
import com.srgec.movies_app.model.User;
import com.srgec.movies_app.repository.UserReepository;

@Service
public class UserService {
    private final UserReepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public UserService(UserReepository repository, PasswordEncoder encoder, JwtService jwtService) {
        this.repository = repository;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public User register(User user)throws Exception {
        Optional<User> foundUser = repository.findByEmail(user.getEmail());// founduser is an optional user
        if (foundUser.isPresent()) {
            throw new Exception("User already exist with this email");
        }
        String encodedPassword = encoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        return repository.save(user);
    }

    public String login(String email, String password) throws Exception {
        // check if user exists by email
        repository.findByEmail(email);
        Optional<User> foundUser = repository.findByEmail(email);// founduser is an optional user
        if (!foundUser.isPresent()) {
            throw new RuntimeException("User not found");
        }
        // check if password is correct
        User user = foundUser.get();
        boolean matches = encoder.matches(password, user.getPassword());
        if (!matches) {
            throw new RuntimeException("Invalid Password");
        }
        return jwtService.generateToken(email);

    }
}
