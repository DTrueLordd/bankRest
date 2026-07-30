package com.example.bankcards.service;

import com.example.bankcards.dto.RegisterRequest;
import com.example.bankcards.entity.User;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.util.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.bankcards.exception.InstanceAlreadyExistsException;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public User createUser(RegisterRequest request) {
        System.out.println("CREATE USER CALLED");
        if (userRepository.existsByUsername(request.getUsername()))
            throw new InstanceAlreadyExistsException("User with that username already exists");

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ADMIN);

        System.out.println("Service call: " + user.getRole().toString());
        return userRepository.save(user);

    }
}
