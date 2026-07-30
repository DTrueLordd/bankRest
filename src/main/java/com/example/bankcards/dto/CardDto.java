package com.example.bankcards.dto;

import com.example.bankcards.entity.User;
import com.example.bankcards.util.CardStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class CardDto {
    private UUID id;
    private String number;
    private String holder_name;

    private LocalDate expiryDate;

    private CardStatus status;
    private BigDecimal money;
}
