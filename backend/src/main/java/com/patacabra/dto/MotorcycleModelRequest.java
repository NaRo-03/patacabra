package com.patacabra.dto;

import com.patacabra.model.MotorcycleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record MotorcycleModelRequest(
        @NotBlank @Size(max = 50) String brand,
        @NotBlank @Size(max = 50) String name,
        @Positive int displacement,
        MotorcycleType type,
        @Positive BigDecimal recommendedPrice
) {
}
