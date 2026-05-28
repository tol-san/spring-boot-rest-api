package com.spring.springbootrestapi.service;

import com.spring.springbootrestapi.domain.Coffee;
import com.spring.springbootrestapi.dto.CoffeeResponse;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CoffeeService {
    List<CoffeeResponse> getCoffees();
    Optional<CoffeeResponse> getCoffee(Integer id);
    List<CoffeeResponse> searchCoffees(String name, BigDecimal price);
}
