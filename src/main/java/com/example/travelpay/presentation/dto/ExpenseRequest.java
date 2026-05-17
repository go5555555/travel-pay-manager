package com.example.travelpay.presentation.dto;

import java.math.BigDecimal;

public record ExpenseRequest(
        Integer groupId,
        Integer eventId,
        Integer payUserId,
        String type,
        BigDecimal totalAmount
) {
}
