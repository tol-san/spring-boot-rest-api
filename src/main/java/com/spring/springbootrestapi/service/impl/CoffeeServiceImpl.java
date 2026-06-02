package com.spring.springbootrestapi.service.impl;

import com.spring.springbootrestapi.domain.Coffee;
import com.spring.springbootrestapi.dto.CoffeeResponse;
import com.spring.springbootrestapi.dto.CreateCoffeeRequest;
import com.spring.springbootrestapi.dto.UpdateCoffeeRequest;
import com.spring.springbootrestapi.repository.CoffeeRepository;
import com.spring.springbootrestapi.service.CoffeeService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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
    public void deleteCoffeeById(Integer id) {
        boolean removed = coffeeRepository.getBeanCoffee().removeIf(coffee -> coffee.getId().equals(id));
        if (!removed) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    String.format("Coffee with ID %d not found", id)
            );
        }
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

    @Override
    public CoffeeResponse updateCoffeeById(Integer id, UpdateCoffeeRequest updateCoffeeRequest) {
        return coffeeRepository.getBeanCoffee()
                .stream()
                .filter(coffee -> coffee.getId().equals(id))
                .findFirst()
                .map(oldCoffee -> {
                    oldCoffee.setName(updateCoffeeRequest.name());
                    oldCoffee.setDescription(updateCoffeeRequest.description());
                    oldCoffee.setPrice(updateCoffeeRequest.price());
                    return oldCoffee;
                })
                .map(newCoffee -> new CoffeeResponse(newCoffee.getName(), newCoffee.getPrice(), newCoffee.getDescription()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Coffee not found"));

    }
}
