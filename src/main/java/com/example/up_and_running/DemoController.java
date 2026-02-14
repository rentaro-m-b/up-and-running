package com.example.up_and_running;

import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(value = "/coffees")
public class DemoController {
    private final CoffeeRepository coffeeRepository;

    public DemoController(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    @GetMapping
    Iterable<Coffee> getCoffees() {
        return coffeeRepository.findAll();
    }

    @GetMapping("/{id}")
    Optional<Coffee> getCoffeeById(@PathVariable String id) {
        return coffeeRepository.findById(id);
    }

    @PostMapping
    Coffee createCoffee(@RequestBody Coffee request) {
        request.setId(UUID.randomUUID().toString());
        coffeeRepository.save(request);
        return request;
    }

    @PutMapping("/{id}")
    Iterable<Coffee> updateCoffee(
            @PathVariable String id,
            @RequestBody Coffee request
    ) {
        coffeeRepository.save(request);
        return coffeeRepository.findAll();
    }

    @DeleteMapping("/{id}")
    void deleteCoffee(@PathVariable String id) {
        coffeeRepository.deleteById(id);
    }
}
