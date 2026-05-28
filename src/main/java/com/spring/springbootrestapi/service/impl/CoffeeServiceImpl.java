package com.spring.springbootrestapi.service.impl;

import com.spring.springbootrestapi.domain.Coffee;
import com.spring.springbootrestapi.dto.CoffeeResponse;
import com.spring.springbootrestapi.repository.CoffeeRepository;
import com.spring.springbootrestapi.service.CoffeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoffeeServiceImpl implements CoffeeService {
    private final CoffeeRepository coffeeRepository;

    public CoffeeServiceImpl(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    @Override
    public List<CoffeeResponse> getCoffees() {
        return coffeeRepository.beanCoffee().stream()
                .map(coffee -> new CoffeeResponse(coffee.getName(), coffee.getDescription()))
                .toList();
    }
}
