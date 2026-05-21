package com.example.travelpay.presentation.dto;

import com.example.travelpay.domain.entity.Settlements;

import java.util.List;

public record SettlementResponse(
        List<Settlements> settlement
) {
}
