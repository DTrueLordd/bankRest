package com.example.bankcards.dto;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.User;
import com.example.bankcards.util.CardRequestStatus;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class CardBlockRequestDto {
    private UUID id;
    private UUID cardId;
    private UUID userId;
    private CardRequestStatus status;
    private LocalDateTime issuedAt;
}
