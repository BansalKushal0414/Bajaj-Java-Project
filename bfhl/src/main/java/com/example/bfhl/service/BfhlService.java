package com.example.bfhl.service;

import com.example.bfhl.dto.DataRequestDto;
import com.example.bfhl.dto.DataResponseDto;

public interface BfhlService {
    DataResponseDto processData(DataRequestDto request);
}