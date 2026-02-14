package com.example.up_and_running;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/coffees")
public class DemoController {
    private List<Coffee> coffees = new ArrayList<>();

    public DemoController() {
        coffees.addAll(List.of(
            new Coffee("Café Cereza"),
            new Coffee("Café Ganador"),
            new Coffee("Café Lareño"),
            new Coffee("Café Três Pontas")
        ));
    }

    @GetMapping
    Iterable<Coffee> getCoffees() {
        return coffees;
    }

    @GetMapping("/{id}")
    Optional<Coffee> getCoffeeById(@PathVariable String id) {
        for (Coffee c: coffees) {
            if (c.getId().equals(id)) {
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }

    @PostMapping
    Coffee createCoffee(@RequestBody Coffee request) {
        coffees.add(request);
        return request;
    }

    @PutMapping("/{id}")
    Iterable<Coffee> updateCoffee(
            @PathVariable String id,
            @RequestBody Coffee request
    ) {
        coffees = coffees.stream()
                .map(coffee -> Objects.equals(coffee.getId(), id) ? request : coffee)
                .toList();
        return coffees;
    }

    @DeleteMapping("/{id}")
    void deleteCoffee(@PathVariable String id) {
        coffees.removeIf(coffee -> coffee.getId().equals(id));
    }
}
