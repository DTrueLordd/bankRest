package com.example.bankcards.service;

import com.example.bankcards.dto.CardDto;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.mapper.CardMapper;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.security.CustomUserDetails;
import com.example.bankcards.util.CardGenerator;
import com.example.bankcards.util.CardMask;
import com.example.bankcards.util.CardStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardService {
    private final CardRepository cardRepository;
    private final CardMapper cardMapper;
    private final UserRepository userRepository;
    private final CardGenerator cardGenerator;



    public Card findCard(UUID cardId){
        return cardRepository.findById(cardId).orElseThrow(() -> new ResourceNotFoundException("Card not found"));
    }
    public Card findCardByNumber(String number){
        return cardRepository.findByNumber(number).orElseThrow();
    }

    public Page<CardDto> findAllCards(int size, int page) {
        return cardRepository.findAll(PageRequest.of(page, size)).map(cardMapper::toDto);
    }


    public Page<CardDto> findUserCards(UUID userId, int size, int page) {
        return cardRepository.findAllByUserId(userId, PageRequest.of(page, size)).map(cardMapper::toDto);

    }

    @PreAuthorize("@cardSecurity.canAccessCard(#cardId)")
    public CardDto getCardDto(UUID cardId) {
        return cardMapper.toDto(findCard(cardId));
    }

    private CardDto changeStatus(UUID cardId, CardStatus status) {
        Card card = findCard(cardId);
        if(card.getStatus() == status)
            throw new IllegalArgumentException("The card is already " + status.toString());
        card.setStatus(status);
        return cardMapper.toDto(card);
    }

    public CardDto blockCard(UUID cardId) {


        return changeStatus(cardId, CardStatus.BLOCKED);
    }

    public CardDto unblockCard(UUID cardId) {
        return changeStatus(cardId, CardStatus.ACTIVE);
    }

    @PreAuthorize("@cardSecurity.canAccessCard(#cardId)")
    public BigDecimal checkMoney(UUID cardId) {
        return findCard(cardId).getMoney();
    }

    public CardDto createCard(){

        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Card card = Card.builder()
                .user(userRepository.findById(userDetails.getId()).orElseThrow(()->new ResourceNotFoundException("User not found")))
                .number(cardGenerator.generateCardNumber())
                .money(BigDecimal.ZERO)
                .status(CardStatus.ACTIVE)
                .expiryDate(LocalDate.now().plusYears(4))
                .build();

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        System.out.println("Auth call: " + authentication.getAuthorities());

        return cardMapper.toDto(cardRepository.save(card));
    }


}
