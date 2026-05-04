package com.example.travelpay.domain.valueobject;

import java.math.BigDecimal;

public record SplitResult(
        BigDecimal memberCount,
        BigDecimal splitAmount,
        BigDecimal fractionAmount
){
}
