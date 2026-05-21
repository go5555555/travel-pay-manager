package com.example.travelpay.application;

import com.example.travelpay.domain.entity.Settlements;
import com.example.travelpay.domain.repository.SettlementRepository;
import com.example.travelpay.domain.service.SettlementDomainService;
import com.example.travelpay.domain.valueobject.SplitResult;
import com.example.travelpay.mapper.SettlementMapper;
import com.example.travelpay.presentation.dto.SettlementRequest;
import com.example.travelpay.presentation.dto.SettlementResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SettlementApplicationService {
    private final SettlementDomainService settlementDomainService;
    private final SettlementRepository settlementRepository;
    private final SettlementMapper settlementMapper;

    @Transactional
    public SplitResult calculateInitialSplit(Integer memberCount, BigDecimal totalAmount) {
        return settlementDomainService.splitTheBill(memberCount, totalAmount);
    }


    @Transactional
    public SettlementResponse register(SettlementRequest request) {
        List<Settlements> entities = settlementMapper.toEntityList(request);
        List<Settlements> settlements = settlementRepository.saveAll(entities);

        return new SettlementResponse(settlements);
    }
}