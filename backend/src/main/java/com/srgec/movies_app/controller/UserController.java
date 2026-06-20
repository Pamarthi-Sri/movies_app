package com.srgec.movies_app.controller;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.srgec.movies_app.dto.LoginRequest;
import com.srgec.movies_app.model.User;
import com.srgec.movies_app.service.UserService;
@CrossOrigin(origins="*")
@RestController
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    
    @PostMapping("/register")
    public User register(@RequestBody User user)throws Exception{
        return service.register(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginrequest)throws Exception{
        return service.login(loginrequest.getEmail(),loginrequest.getPassword());
    }



}