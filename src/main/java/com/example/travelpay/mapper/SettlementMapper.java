package com.example.travelpay.mapper;

import com.example.travelpay.domain.entity.Settlements;
import com.example.travelpay.presentation.dto.SettlementRequest;
import com.example.travelpay.presentation.dto.UserPaymentRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collections;
import java.util.List;

@Mapper(componentModel = "spring")
public interface SettlementMapper {

    default List<Settlements> toEntityList(SettlementRequest dto) {
        if (dto == null || dto.personalAmounts() == null) {
            return Collections.emptyList();
        }

        return dto.personalAmounts().stream()
                .map(payment -> toEntity(dto, payment))
                .toList();
    }

    @Mapping(source = "dto.expenseId", target = "expenseId")
    @Mapping(source = "dto.creditorId", target = "creditorId") // 支払った人
    @Mapping(source = "payment.debtorId", target = "debtorId") // 割り勘対象の人
    @Mapping(source = "payment.splitAmount", target = "splitAmount")
    Settlements toEntity(SettlementRequest dto, UserPaymentRequest payment);
}
