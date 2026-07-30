package com.example.bankcards.service;

import com.example.bankcards.dto.CardBlockRequestDto;
import com.example.bankcards.dto.CreateCardBlockRequest;
import com.example.bankcards.entity.CardBlockRequest;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.mapper.CardBlockRequestMapper;
import com.example.bankcards.repository.CardBlockRequestRepository;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.security.CustomUserDetails;
import com.example.bankcards.util.CardRequestStatus;
import com.example.bankcards.util.CardStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardBlockRequestService {

    private final CardBlockRequestMapper cardBlockRequestMapper;
    private final CardBlockRequestRepository cardBlockRequestRepository;
    private final UserRepository userRepository;
    private final CardRepository cardRepository;


    @PreAuthorize("@cardSecurity.canAccessCard(#request.getCardId())")
    public CardBlockRequestDto requestBlock(CreateCardBlockRequest request){
        CardBlockRequest cardBlockRequest = new CardBlockRequest();
        cardBlockRequest.setStatus(CardRequestStatus.PENDING);
        cardBlockRequest.setCard(cardRepository.findById(request.getCardId()).orElseThrow(()->new ResourceNotFoundException("Card not found")));
        cardBlockRequest.setIssuedAt(LocalDateTime.now());
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        cardBlockRequest.setUser(userRepository.findById(userDetails.getId()).orElseThrow(()-> new ResourceNotFoundException("User does not exist")));
        return cardBlockRequestMapper.toDto(cardBlockRequestRepository.save(cardBlockRequest));
    }

    public Page<CardBlockRequestDto> findAllPending(int size, int page){
        Page<CardBlockRequest> requestPage = cardBlockRequestRepository.findAllByStatus(CardRequestStatus.PENDING, PageRequest.of(page, size));
        return requestPage.map(cardBlockRequestMapper::toDto);
    }

    private CardBlockRequestDto changeStatus(UUID requestId, CardRequestStatus status){
        CardBlockRequest request = cardBlockRequestRepository.findById(requestId)
                .orElseThrow(()->new ResourceNotFoundException("Request not found"));

        request.setStatus(status);
        return cardBlockRequestMapper.toDto(request);
    }

    public CardBlockRequestDto approveRequest(UUID requestId){
        return changeStatus(requestId, CardRequestStatus.APPROVED);
    }
    public CardBlockRequestDto rejectRequest(UUID requestId){
        return changeStatus(requestId, CardRequestStatus.DENIED);
    }
}
