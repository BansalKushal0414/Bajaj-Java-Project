package com.example.bfhl.controller;

import com.example.bfhl.dto.DataRequestDto;
import com.example.bfhl.dto.DataResponseDto;
import com.example.bfhl.service.BfhlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
@CrossOrigin(origins = "*") // Cross-origin handling
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    public ResponseEntity<DataResponseDto> handlePostRequest(@RequestBody DataRequestDto request) {
        DataResponseDto response = bfhlService.processData(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<java.util.Map<String, Integer>> handleGetRequest() {
        java.util.Map<String, Integer> response = new java.util.HashMap<>();
        response.put("operation_code", 1);
        return ResponseEntity.ok(response);
    }
}