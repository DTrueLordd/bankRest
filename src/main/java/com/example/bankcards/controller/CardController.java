package com.example.bankcards.controller;

import com.example.bankcards.dto.CardDto;
import com.example.bankcards.dto.TransactionDto;
import com.example.bankcards.dto.TransferRequest;
import com.example.bankcards.security.CustomUserDetails;
import com.example.bankcards.service.CardService;
import com.example.bankcards.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/cards")
public class CardController {
    private final CardService cardService;
    private final TransactionService transactionService;

    @GetMapping
    public ResponseEntity<Page<CardDto>> getMyCards(@AuthenticationPrincipal CustomUserDetails user,
                                                    @RequestParam(defaultValue = "10") int size,
                                                    @RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(cardService.findUserCards(user.getId(), size, page));
    }

    @GetMapping("/{cardId}")
    public ResponseEntity<CardDto> getCard(@PathVariable UUID cardId) {
        return ResponseEntity.ok(cardService.getCardDto(cardId));
    }


    @PostMapping("/acquireCard")
    public ResponseEntity<CardDto> createCard() {
        return ResponseEntity.status(HttpStatus.CREATED).body(cardService.createCard());
    }

    @GetMapping("/{cardId}/balance")
    public ResponseEntity<BigDecimal> checkBalance(@PathVariable UUID cardId) {
        return ResponseEntity.ok(cardService.checkMoney(cardId));
    }


    @PostMapping("/{cardId}/transfer")
    public ResponseEntity<TransactionDto> transferMoney(@PathVariable UUID cardId, @RequestBody TransferRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                transactionService.transferMoney(cardId, request)
        );
    }


}
