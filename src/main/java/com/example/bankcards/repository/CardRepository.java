package com.example.bankcards.repository;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.User;
import com.example.bankcards.util.CardStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CardRepository extends JpaRepository<Card, UUID> {

    Page<Card> findAllByStatus(CardStatus status, Pageable pageable);

    Page<Card> findByUser(User user, Pageable pageable);

    Boolean existsByIdAndUserId(UUID id, UUID user_id);

    Page<Card> findAllByUserId(UUID userId, Pageable pageable);

    Optional<Card> findByNumber(String number);
}
