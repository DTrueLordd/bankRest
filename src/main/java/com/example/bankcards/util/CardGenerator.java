package com.example.bankcards.util;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Random;

@Component
public class CardGenerator {
    private static final SecureRandom RANDOM = new SecureRandom();

    public String generateCardNumber(){

        String bin = "427653";
        int control = 0;
        StringBuilder sb = new StringBuilder(bin);

        for(int i = 0; i<9; i++){
            sb.append(RANDOM.nextInt(0,10));
        }


        boolean doubleDigit = true;

        for (int i = sb.length() - 1; i >= 0; i--) {
            int digit = sb.charAt(i) - '0';

            if (doubleDigit) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }

            control += digit;
            doubleDigit = !doubleDigit;
        }
        control = (10 - (control % 10)) % 10;
        sb.insert(4, " ");
        sb.insert(9, " ");
        sb.insert(14, " ");
        return sb.append(control).toString();

    }
}
