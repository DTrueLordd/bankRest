package com.example.bankcards.controller;

import com.example.bankcards.dto.CardDto;
import com.example.bankcards.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cards/admin")
@RequiredArgsConstructor
public class CardAdminController {
    private final CardService cardService;

    @GetMapping("/{userId}")
    public ResponseEntity<Page<CardDto>> getUserCards(@PathVariable UUID userId, @RequestParam int size, @RequestParam int page){
        return ResponseEntity.ok(cardService.findUserCards(userId,size, page));
    }

    @PatchMapping("/{cardId}/block")
    public ResponseEntity<CardDto> blockCard(@PathVariable UUID cardId) {
        return ResponseEntity.ok(cardService.blockCard(cardId));
    }

    @PatchMapping("/{cardId}/unblock")
    public ResponseEntity<CardDto> unblockCard(@PathVariable UUID cardId) {
        return ResponseEntity.ok(cardService.unblockCard(cardId));
    }
}
