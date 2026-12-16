package com.patacabra.dto;

import com.patacabra.model.Motorcycle;
import com.patacabra.model.MotorcycleType;

import java.math.BigDecimal;

public record MotorcycleModelResponse(
        Long id,
        String brand,
        String name,
        int displacement,
        MotorcycleType type,
        BigDecimal recommendedPrice
) {
}
