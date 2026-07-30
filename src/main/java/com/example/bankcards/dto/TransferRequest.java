package com.example.bankcards.dto;

import com.example.bankcards.util.TransactionStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class TransferRequest {
    private String receiverCardNumber;

    private BigDecimal amount;

    private String description;

}
