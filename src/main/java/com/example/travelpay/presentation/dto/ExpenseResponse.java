package com.example.travelpay.presentation.dto;

import java.math.BigDecimal;
import java.util.List;

public record ExpenseResponse(
        Integer expenseId,
        Integer groupId,
        Integer eventId,
        String eventName,
        Integer payUserId,
        String type,
        BigDecimal totalAmount
) {
}
