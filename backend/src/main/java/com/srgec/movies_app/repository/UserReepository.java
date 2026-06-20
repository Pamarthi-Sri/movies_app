package com.srgec.movies_app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srgec.movies_app.model.User;

@Repository
public interface UserReepository extends JpaRepository<User,Integer>{
    
    //finds the Users by emails
    Optional<User> findByEmail(String email);
    //search for a user by email containing a query String
    List<User> findByEmailContaining(String query);
    //search for a User by email starting with query Query string
    List<User> findByEmailStartingWith(String query);
    //search for a User by email ending with query Query string
    List<User> findByEmailEndingWith(String query);
    
    List<User> findByUsernameContainingIgnoreCase(String query);

    
} 
