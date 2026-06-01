package com.spring.springbootrestapi.service.impl;

import com.spring.springbootrestapi.domain.Coffee;
import com.spring.springbootrestapi.dto.CoffeeResponse;
import com.spring.springbootrestapi.dto.CreateCoffeeRequest;
import com.spring.springbootrestapi.repository.CoffeeRepository;
import com.spring.springbootrestapi.service.CoffeeService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class CoffeeServiceImpl implements CoffeeService {
    private final CoffeeRepository coffeeRepository;

    public CoffeeServiceImpl(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    @Override
    public List<CoffeeResponse> getCoffees() {
        return coffeeRepository.getBeanCoffee().stream()
                .map(coffee -> new CoffeeResponse(coffee.getName(), coffee.getPrice(), coffee.getDescription()))
                .toList();
    }

    @Override
    public Optional<CoffeeResponse> getCoffee(Integer id) {
        return coffeeRepository.getBeanCoffee()
                .stream()
                .filter(coffee -> coffee.getId().equals(id))
                .map(coffee -> new CoffeeResponse(coffee.getName(), coffee.getPrice(), coffee.getDescription()))
                .findFirst();
    }

    @Override
    public List<CoffeeResponse> searchCoffees(String name, BigDecimal price) {
        return coffeeRepository.getBeanCoffee()
                .stream()
                .filter(coffee ->
                        coffee.getName().toLowerCase().contains(name.toLowerCase()) ||
                                coffee.getPrice().equals(price))
                .map(coffee -> new CoffeeResponse(coffee.getName(), coffee.getPrice(), coffee.getDescription()))
                .toList();
    }

    @Override
    public CoffeeResponse createCoffee(CreateCoffeeRequest request) {
        var coffee = new Coffee();
        coffee.setId(new Random().nextInt(6));
        coffee.setName(request.name());
        coffee.setPrice(request.price());
        coffee.setDescription(request.description());

        coffeeRepository.getBeanCoffee().add(coffee);
        return new CoffeeResponse(coffee.getName(), coffee.getPrice(), coffee.getDescription());
    }
}
