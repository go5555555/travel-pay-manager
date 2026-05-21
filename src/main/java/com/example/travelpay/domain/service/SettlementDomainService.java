package com.example.travelpay.domain.service;

import com.example.travelpay.domain.valueobject.SplitResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class SettlementDomainService {
    public SplitResult splitTheBill(Integer memberCount, BigDecimal totalAmount) {
        BigDecimal memberCountBD = BigDecimal.valueOf(memberCount);
        BigDecimal rest = totalAmount.remainder(memberCountBD);

        BigDecimal splitAmount;
        BigDecimal fractionAmount = BigDecimal.ZERO;

        if (rest.compareTo(BigDecimal.ZERO) == 0) {
            splitAmount = totalAmount.divide(memberCountBD, 0, RoundingMode.DOWN);
        } else {
            splitAmount = totalAmount.divide(memberCountBD, 0, RoundingMode.DOWN);
            fractionAmount = totalAmount.remainder(memberCountBD);
        }
        return new SplitResult(memberCountBD, splitAmount, fractionAmount);
    }

}
