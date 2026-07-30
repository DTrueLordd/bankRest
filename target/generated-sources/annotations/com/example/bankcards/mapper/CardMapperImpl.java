package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardDto;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-30T13:55:00+0500",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.9 (Oracle Corporation)"
)
@Component
public class CardMapperImpl implements CardMapper {

    @Override
    public CardDto toDto(Card card) {
        if ( card == null ) {
            return null;
        }

        CardDto cardDto = new CardDto();

        cardDto.setHolder_name( cardUserUsername( card ) );
        cardDto.setId( card.getId() );
        cardDto.setNumber( card.getNumber() );
        cardDto.setExpiryDate( card.getExpiryDate() );
        cardDto.setStatus( card.getStatus() );
        cardDto.setMoney( card.getMoney() );

        afterMapping( card, cardDto );

        return cardDto;
    }

    private String cardUserUsername(Card card) {
        User user = card.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getUsername();
    }
}
