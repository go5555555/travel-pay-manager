package com.example.travelpay.presentation.dto;

import com.example.travelpay.domain.entity.Expenses;

import java.math.BigDecimal;
import java.util.List;

public record ExpenseResponse(
        Expenses expense
) {
}
