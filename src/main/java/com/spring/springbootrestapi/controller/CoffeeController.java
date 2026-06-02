package com.spring.springbootrestapi.controller;

import com.spring.springbootrestapi.domain.Coffee;
import com.spring.springbootrestapi.dto.CoffeeResponse;
import com.spring.springbootrestapi.dto.CreateCoffeeRequest;
import com.spring.springbootrestapi.dto.UpdateCoffeeRequest;
import com.spring.springbootrestapi.repository.CoffeeRepository;
import com.spring.springbootrestapi.service.CoffeeService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/coffees")
public class CoffeeController {

    private final CoffeeService coffeeService;
    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    @GetMapping
    public List<CoffeeResponse> getCoffees() {
        return coffeeService.getCoffees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoffeeResponse> getCoffee(
            @PathVariable Integer id
    ){
        return coffeeService.getCoffee(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity< List<CoffeeResponse>> searchCoffees(
            @RequestParam(required = false, defaultValue = "") String name,
            @RequestParam(required = false, defaultValue = "0.0") BigDecimal price
    ){
        List<CoffeeResponse> results = coffeeService.searchCoffees(name, price);
        return ResponseEntity.ok(results);
    }

    @PostMapping()
    public ResponseEntity<CoffeeResponse> addCoffee(
            @Valid @RequestBody CreateCoffeeRequest request
            ){
        var coffee = coffeeService.createCoffee(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(coffee);
    }
    @PutMapping("/{id}")
    public CoffeeResponse updateCoffeeById(
            @PathVariable Integer id,
            @Valid @RequestBody UpdateCoffeeRequest request
            ) {
        return coffeeService.updateCoffeeById(id, request);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteCoffeeById(@PathVariable Integer id){
        coffeeService.deleteCoffeeById(id);
    }
}
