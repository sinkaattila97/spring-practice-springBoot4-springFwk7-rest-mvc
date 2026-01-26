package com.example.spring7.controller;

import com.example.spring7.model.Coffee;
import com.example.spring7.services.CoffeeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
public class CoffeeController {
    private final CoffeeService coffeeService;

    @RequestMapping(value = "/api/v1/coffee", method = RequestMethod.GET)
    public List<Coffee> listCoffees() {
        return coffeeService.getAllCoffees();
    }

    @RequestMapping(value = "/api/v1/coffee/{id}", method = RequestMethod.GET)
    public Coffee getCoffeeById(@PathVariable("id") UUID id) {
        return coffeeService.getCoffeeById(id);
    }


}
