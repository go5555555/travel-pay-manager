package com.example.travelpay.domain.service;

import com.example.travelpay.domain.valueobject.SplitResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class ExpenseDomainService {
    public SplitResult splitTheBill(BigDecimal memberCount, BigDecimal totalAmount) {
        BigDecimal rest = totalAmount.remainder(memberCount);

        BigDecimal splitAmount;
        BigDecimal fractionAmount = BigDecimal.ZERO;

        if (rest.compareTo(BigDecimal.ZERO) == 0) {
            splitAmount = totalAmount.divide(memberCount, 0, RoundingMode.DOWN);
        } else {
            splitAmount = totalAmount.divide(memberCount, 0, RoundingMode.DOWN);
            fractionAmount = totalAmount.remainder(memberCount);
        }
        return new SplitResult(memberCount, splitAmount, fractionAmount);
    }

}
