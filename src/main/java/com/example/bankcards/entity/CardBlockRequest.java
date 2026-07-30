package com.example.bankcards.entity;


import com.example.bankcards.util.CardRequestStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
public class CardBlockRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "card_id")
    private Card card;
    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private CardRequestStatus status;

    private LocalDateTime issuedAt;
}
