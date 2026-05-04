package com.example.travelpay.presentation.controller;

import com.example.travelpay.application.ExpenseApplicationService;
import com.example.travelpay.presentation.dto.ExpenseRequest;
import com.example.travelpay.presentation.dto.ExpenseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/expense")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseApplicationService expenseApplicationService;

    @PostMapping("/register")
    public ResponseEntity<ExpenseResponse> expenseRegister(@RequestBody ExpenseRequest request) {
        ExpenseResponse response = expenseApplicationService.register(request);
        return ResponseEntity.ok(response);
    }
}
