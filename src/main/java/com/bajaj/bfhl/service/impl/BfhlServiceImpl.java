package com.bajaj.bfhl.service.impl;

import com.bajaj.bfhl.dto.BfhlRequestDto;
import com.bajaj.bfhl.dto.BfhlResponseDto;
import com.bajaj.bfhl.service.BfhlService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Value("${bfhl.user-id}")
    private String userId;

    @Value("${bfhl.email}")
    private String email;

    @Value("${bfhl.roll-number}")
    private String rollNumber;

    // Pattern matching integers (optional sign followed by digits)
    private static final Pattern NUMERIC_PATTERN = Pattern.compile("^[+-]?\\d+$");
    
    // Pattern matching pure alphabets
    private static final Pattern ALPHABETIC_PATTERN = Pattern.compile("^[a-zA-Z]+$");

    @Override
    public BfhlResponseDto processData(BfhlRequestDto request) {
        if (request == null || request.getData() == null) {
            return new BfhlResponseDto(
                    false,
                    userId,
                    email,
                    rollNumber,
                    Collections.emptyList(),
                    Collections.emptyList(),
                    Collections.emptyList(),
                    Collections.emptyList(),
                    "0",
                    ""
            );
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        BigInteger sum = BigInteger.ZERO;

        for (String item : request.getData()) {
            if (item == null) {
                continue;
            }

            if (NUMERIC_PATTERN.matcher(item).matches()) {
                BigInteger num = new BigInteger(item);
                sum = sum.add(num);

                // Check even/odd (even if negative)
                if (num.mod(BigInteger.valueOf(2)).equals(BigInteger.ZERO)) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (ALPHABETIC_PATTERN.matcher(item).matches()) {
                alphabets.add(item.toUpperCase());
            } else {
                specialCharacters.add(item);
            }
        }

        String concatString = calculateConcatString(request.getData());

        return new BfhlResponseDto(
                true,
                userId,
                email,
                rollNumber,
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                sum.toString(),
                concatString
        );
    }

    private String calculateConcatString(List<String> data) {
        List<Character> letters = new ArrayList<>();
        for (String item : data) {
            if (item != null) {
                for (char c : item.toCharArray()) {
                    if (Character.isLetter(c)) {
                        letters.add(c);
                    }
                }
            }
        }

        // Reverse the list of characters
        Collections.reverse(letters);

        // Build the alternating caps string
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < letters.size(); i++) {
            char c = letters.get(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }

        return sb.toString();
    }
}
