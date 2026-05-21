package com.example.travelpay.presentation.dto;

public record UserPaymentRequest(
        Integer debtorId,
        Integer splitAmount
) {}
