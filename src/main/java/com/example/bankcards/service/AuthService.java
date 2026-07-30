package com.example.bankcards.service;

import com.example.bankcards.dto.AuthRequest;
import com.example.bankcards.dto.AuthResponse;
import com.example.bankcards.dto.RegisterRequest;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtUtils jwtUtils;
    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthResponse authenticateUser(AuthRequest request){

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(()->new BadCredentialsException("Incorrect username or password"));
        if(passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            String token = jwtUtils.generateToken(user.getId(), user.getRole());
            return new AuthResponse(token);
        }
        else throw new BadCredentialsException("Incorrect username or password");
    }

    public AuthResponse registerUser(RegisterRequest request){
        User user = userService.createUser(request);
        return new AuthResponse(jwtUtils.generateToken(user.getId(),user.getRole()));
    }
}
