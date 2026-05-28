package com.spring.springbootrestapi.dto;

import java.math.BigDecimal;

public record CoffeeResponse(
        String name,
        String description,
        BigDecimal price
) {
}
