package com.example.bankcards.security;

import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.util.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CardSecurity {
    private final CardRepository cardRepository;


    public boolean canAccessCard(UUID cardId) {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userDetails.getRole() == Role.ADMIN || cardRepository.existsByIdAndUserId(cardId, userDetails.getId());
    }

   public boolean canAccessUser(UUID userId) {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userDetails.getRole() == Role.ADMIN || userDetails.getId() == userId;
    }
}
