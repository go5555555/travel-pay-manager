package com.example.travelpay.presentation.dto;

import java.math.BigDecimal;
import java.util.List;

public record ExpenseResponse(
        Integer groupId,
        Integer eventId,
        Integer expenseId,
        String eventName,
        Integer payUserId,
        String type,
        BigDecimal totalAmount,
        BigDecimal splitAmount,
        BigDecimal fractionAmount,
        BigDecimal memberCount,
        List<MemberResponse> memberResponse
) {
}
