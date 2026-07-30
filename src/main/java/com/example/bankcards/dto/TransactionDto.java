package com.example.bankcards.dto;

import com.example.bankcards.entity.Card;
import com.example.bankcards.util.TransactionStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
public class TransactionDto {
    private UUID id;


    private UUID senderCardId;

    private UUID receiverCardId;

    private BigDecimal amount;

    private String description;

    private TransactionStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime completedAt;
}
