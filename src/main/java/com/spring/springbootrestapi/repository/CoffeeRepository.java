package com.spring.springbootrestapi.repository;

import com.spring.springbootrestapi.domain.Coffee;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Repository
public class CoffeeRepository {

    @Bean
    public List<Coffee> beanCoffee() {
        var coffee1 = new Coffee(1, "Hot latte", "50%", BigDecimal.valueOf(1.30));
        var coffee2 = new Coffee(2, "Iced Americano", "0%", BigDecimal.valueOf(2.00));
        var coffee3 = new Coffee(3, "Cappuccino", "60%", BigDecimal.valueOf(2.50));
        var coffee4 = new Coffee(4, "Caramel Macchiato", "80%", BigDecimal.valueOf(3.00));
        return Arrays.asList(coffee1, coffee2, coffee3, coffee4);
    }
}
