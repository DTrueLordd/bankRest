package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardBlockRequestDto;
import com.example.bankcards.entity.CardBlockRequest;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")

public interface CardBlockRequestMapper {
    CardBlockRequestDto toDto(CardBlockRequest cardBlockRequest);
}
