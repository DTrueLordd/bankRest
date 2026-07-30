package com.example.bankcards.util;

import org.springframework.stereotype.Component;

@Component
public class CardMask {
    public static String mask(String number){
        return "**** **** **** " +number.substring(14);
    }
}
