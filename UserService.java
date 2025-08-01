package com.example.jobportal.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.jobportal.model.User;
import com.example.jobportal.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    public User registerUser(User user) {
        return userRepository.save(user);
    }
}
