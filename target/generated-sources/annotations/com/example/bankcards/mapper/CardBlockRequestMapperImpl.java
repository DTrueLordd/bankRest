package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardBlockRequestDto;
import com.example.bankcards.entity.CardBlockRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-30T13:55:01+0500",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.9 (Oracle Corporation)"
)
@Component
public class CardBlockRequestMapperImpl implements CardBlockRequestMapper {

    @Override
    public CardBlockRequestDto toDto(CardBlockRequest cardBlockRequest) {
        if ( cardBlockRequest == null ) {
            return null;
        }

        CardBlockRequestDto cardBlockRequestDto = new CardBlockRequestDto();

        cardBlockRequestDto.setId( cardBlockRequest.getId() );
        cardBlockRequestDto.setStatus( cardBlockRequest.getStatus() );
        cardBlockRequestDto.setIssuedAt( cardBlockRequest.getIssuedAt() );

        return cardBlockRequestDto;
    }
}
