package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardDto;
import com.example.bankcards.entity.Card;
import com.example.bankcards.util.CardMask;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")


public interface CardMapper {

    @Mapping(
            target = "holder_name",
            source = "user.username"
    )
    CardDto toDto(Card card);

    @AfterMapping
    default void afterMapping(Card card, @MappingTarget CardDto dto) {
        dto.setNumber(CardMask.mask(card.getNumber()));
    }
}
