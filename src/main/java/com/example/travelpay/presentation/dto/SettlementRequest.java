package com.example.travelpay.presentation.dto;

import java.util.List;

public record SettlementRequest(
        Integer expenseId,
        Integer creditorId,
        Integer totalAmount,
        List<UserPaymentRequest> personalAmounts
) {
}