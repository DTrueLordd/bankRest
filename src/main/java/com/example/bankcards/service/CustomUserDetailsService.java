package com.example.bankcards.service;

import com.example.bankcards.entity.User;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public CustomUserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).orElseThrow(()-> new ResourceNotFoundException("User not found"));
        return map(user);
    }
    public CustomUserDetails loadUserById(UUID uuid) throws UsernameNotFoundException {
        User user = userRepository.findById(uuid).orElseThrow(()-> new ResourceNotFoundException("User not found"));
        return map(user);
    }
    private CustomUserDetails map(User user) {
        return new CustomUserDetails(
                user.getId(),
                List.of(new SimpleGrantedAuthority(user.getRole().name())),
                user.getPassword(),
                user.getEmail(),
                user.getRole()
        );
    }
}
