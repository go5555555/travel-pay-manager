package com.example.travelpay.application;

import com.example.travelpay.domain.entity.Settlements;
import com.example.travelpay.domain.repository.*;
import com.example.travelpay.domain.service.ExpenseDomainService;
import com.example.travelpay.mapper.GroupMapper;
import com.example.travelpay.mapper.SettlementMapper;
import com.example.travelpay.presentation.dto.SettlementRequest;
import com.example.travelpay.presentation.dto.SettlementResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SettlementApplicationService {

    private final SettlementRepository settlementRepository;
    private final SettlementMapper settlementMapper;

    @Transactional
    public SettlementResponse register(SettlementRequest request) {
        if (!request.isAmountValidation()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "金額の合計が一致しません");
        }
        List<Settlements> entities = request.payments().stream()
                .map(p -> settlementMapper.toEntity(request, p))
                .toList();
        settlementRepository.saveAll(entities);
        return new SettlementResponse();
    }

}