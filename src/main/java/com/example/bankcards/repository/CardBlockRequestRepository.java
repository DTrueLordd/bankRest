package com.example.bankcards.repository;

import com.example.bankcards.entity.CardBlockRequest;
import com.example.bankcards.util.CardRequestStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CardBlockRequestRepository extends JpaRepository<CardBlockRequest, UUID> {
    Page<CardBlockRequest> findAllByStatus(CardRequestStatus status, Pageable of);
}
