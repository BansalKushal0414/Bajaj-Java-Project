package com.example.bfhl.service.impl;

import com.example.bfhl.dto.DataRequestDto;
import com.example.bfhl.dto.DataResponseDto;
import com.example.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public DataResponseDto processData(DataRequestDto request) {
        DataResponseDto response = new DataResponseDto();

        // Static User Metadata Setup
        response.setUserId("john_doe_17091999"); // Format: full_name_ddmmyyyy
        response.setEmail("john@xyz.com");
        response.setRollNumber("ABCD123");

        try {
            if (request == null || request.getData() == null) {
                response.setSuccess(false);
                return response;
            }

            List<String> oddNumbers = new ArrayList<>();
            List<String> evenNumbers = new ArrayList<>();
            List<String> alphabets = new ArrayList<>();
            List<String> specialCharacters = new ArrayList<>();

            int numericSum = 0;
            StringBuilder rawAlphabetSequence = new StringBuilder();

            // Loop and sort input items
            for (String str : request.getData()) {
                if (str == null || str.isEmpty())
                    continue;

                if (str.matches("-?\\d+")) {
                    // Numeric evaluation
                    int val = Integer.parseInt(str);
                    numericSum += val;
                    if (val % 2 == 0) {
                        evenNumbers.add(str);
                    } else {
                        oddNumbers.add(str);
                    }
                } else if (str.matches("[a-zA-Z]+")) {
                    // Alphabetical evaluation
                    alphabets.add(str.toUpperCase());
                    rawAlphabetSequence.append(str);
                } else {
                    // Special Characters
                    specialCharacters.add(str);
                }
            }

            // Alternating Caps on Reversal Logic
            String reversedSequence = rawAlphabetSequence.reverse().toString();
            StringBuilder alternatingString = new StringBuilder();

            for (int i = 0; i < reversedSequence.length(); i++) {
                char ch = reversedSequence.charAt(i);
                if (i % 2 == 0) {
                    alternatingString.append(Character.toUpperCase(ch));
                } else {
                    alternatingString.append(Character.toLowerCase(ch));
                }
            }

            // Fill Response Object fields
            response.setOddNumbers(oddNumbers);
            response.setEvenNumbers(evenNumbers);
            response.setAlphabets(alphabets);
            response.setSpecialCharacters(specialCharacters);
            response.setSum(String.valueOf(numericSum));
            response.setConcatString(alternatingString.toString());
            response.setSuccess(true);

        } catch (Exception e) {
            response.setSuccess(false);
        }

        return response;
    }
}