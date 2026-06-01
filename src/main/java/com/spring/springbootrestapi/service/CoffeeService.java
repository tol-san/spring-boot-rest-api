package com.spring.springbootrestapi.service;

import com.spring.springbootrestapi.dto.CoffeeResponse;
import com.spring.springbootrestapi.dto.CreateCoffeeRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CoffeeService {
    List<CoffeeResponse> getCoffees();
    Optional<CoffeeResponse> getCoffee(Integer id);
    List<CoffeeResponse> searchCoffees(String name, BigDecimal price);
    CoffeeResponse createCoffee(CreateCoffeeRequest request);
}
