package com.spring.springbootrestapi.dto;

import java.math.BigDecimal;

public record CoffeeResponse(
        String name,
        BigDecimal price,
        String description
) {
}
