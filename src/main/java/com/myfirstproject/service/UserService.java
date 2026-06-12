package com.myfirstproject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.myfirstproject.entity.User;
import com.myfirstproject.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String register(User user) {

        if(userRepository.findByEmail(user.getEmail()) != null) {
            return "Email already exists";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);

        return "User Registered Successfully";
    }

    public User login(String email, String password) {

        User user = userRepository.findByEmail(email);

        if(user == null) {
            return null;
        }

        if(passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }

        return null;
    }
}