package com.spring.springbootrestapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record UpdateCoffeeRequest(
        @NotBlank(message = "Name is requires")
        @Size(min = 3, max = 255)
        String name,

        @Positive
        @NotNull
        BigDecimal price,

        @Size(min = 3, max = 1000)
        String description
) {
}
