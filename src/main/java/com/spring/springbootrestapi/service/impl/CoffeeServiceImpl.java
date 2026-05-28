package com.spring.springbootrestapi.service.impl;

import com.spring.springbootrestapi.domain.Coffee;
import com.spring.springbootrestapi.dto.CoffeeResponse;
import com.spring.springbootrestapi.repository.CoffeeRepository;
import com.spring.springbootrestapi.service.CoffeeService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class CoffeeServiceImpl implements CoffeeService {
    private final CoffeeRepository coffeeRepository;

    public CoffeeServiceImpl(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    @Override
    public List<CoffeeResponse> getCoffees() {
        return coffeeRepository.beanCoffee().stream()
                .map(coffee -> new CoffeeResponse(coffee.getName(), coffee.getDescription(), coffee.getPrice()))
                .toList();
    }

    @Override
    public Optional<CoffeeResponse> getCoffee(Integer id) {
        return coffeeRepository.beanCoffee()
                .stream()
                .filter(coffee -> coffee.getId().equals(id))
                .map(coffee -> new CoffeeResponse(coffee.getName(), coffee.getDescription(), coffee.getPrice()))
                .findFirst();
    }

    @Override
    public List<CoffeeResponse> searchCoffees(String name, BigDecimal price) {
        return coffeeRepository.beanCoffee()
                .stream()
                .filter(coffee -> {
                    boolean matchName = name.isEmpty()
                            || coffee.getName().toLowerCase().contains(name.toLowerCase());
                    boolean matchesPrice = price == null ||
                            coffee.getPrice().compareTo(price) <= 0;
                    return matchName && matchesPrice;
                })
                .map(coffee -> new CoffeeResponse(coffee.getName(), coffee.getDescription(), coffee.getPrice()))
                .toList();
    }
}
