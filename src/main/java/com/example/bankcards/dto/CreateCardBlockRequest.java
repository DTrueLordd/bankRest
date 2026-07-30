package com.example.bankcards.dto;


import lombok.Getter;

import java.util.UUID;

@Getter
public class CreateCardBlockRequest {
    private UUID cardId;
}
