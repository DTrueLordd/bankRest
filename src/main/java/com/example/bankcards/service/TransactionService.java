package com.example.bankcards.service;

import com.example.bankcards.dto.TransactionDto;
import com.example.bankcards.dto.TransferRequest;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.Transaction;
import com.example.bankcards.exception.BlockedCardException;
import com.example.bankcards.exception.InsufficientFundsException;
import com.example.bankcards.mapper.TransactionMapper;
import com.example.bankcards.repository.TransactionRepository;
import com.example.bankcards.util.CardStatus;
import com.example.bankcards.util.TransactionStatus;
import jakarta.persistence.LockModeType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final CardService cardService;
    private final TransactionMapper transactionMapper;

    @Transactional
    @PreAuthorize("@cardSecurity.canAccessCard(#cardId)")
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    public TransactionDto transferMoney(UUID cardId, TransferRequest request) {


        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Transfer amount must be positive");

        Card senderCard = cardService.findCard(cardId);
        if (senderCard.getMoney().compareTo(request.getAmount()) < 0)
            throw new InsufficientFundsException("Insufficient funds for transfer");

        if (senderCard.getStatus() == CardStatus.BLOCKED)
            throw new BlockedCardException("Can't transfer from a blocked card");


        Card receiverCard = cardService.findCardByNumber(request.getReceiverCardNumber());

        if (senderCard.getId().equals(receiverCard.getId()))
            throw new IllegalArgumentException("Can't transfer to the same card");

        if (senderCard.getStatus() == CardStatus.BLOCKED)
            throw new BlockedCardException("Can't transfer to a blocked card");

        Transaction transaction = Transaction.builder()
                .senderCard(senderCard)
                .receiverCard(receiverCard)
                .status(TransactionStatus.PENDING)
                .description(request.getDescription())
                .amount(request.getAmount())
                .createdAt(LocalDateTime.now())
                .build();
        transactionRepository.save(transaction);

        transaction.setStatus(TransactionStatus.SUCCESS);

        return transactionMapper.toDto(transaction);
    }


    @PreAuthorize("@cardSecurity.canAccessCard(#senderCardId)")
    public Page<TransactionDto> findAllCardTransactions(UUID senderCardId, int size, int page) {
        return transactionRepository.findAllBySenderCardId(senderCardId, PageRequest.of(page, size)).map(transactionMapper::toDto);
    }
}
