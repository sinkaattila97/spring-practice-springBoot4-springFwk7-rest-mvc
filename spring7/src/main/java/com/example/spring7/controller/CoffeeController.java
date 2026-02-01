package com.example.spring7.controller;

import com.example.spring7.model.Coffee;
import com.example.spring7.services.CoffeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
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

    @RequestMapping(value = "/api/v1/coffee", method = RequestMethod.POST)
    public ResponseEntity saveNewCoffee(@RequestBody Coffee coffee) {
        Coffee savedCoffee = coffeeService.saveNewCoffee(coffee);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Location", "/api/v1/coffee/" + savedCoffee.getId().toString());

        return new ResponseEntity(HttpStatus.CREATED);
    }

    @RequestMapping(value = "/api/v1/coffee/{id}", method = RequestMethod.PUT)
    public ResponseEntity updateCoffeeById(@PathVariable("id") UUID id, @RequestBody Coffee coffee) {
        coffeeService.updateCoffee(id, coffee);
        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }

    @RequestMapping(value = "/api/v1/coffee/{id}", method = RequestMethod.DELETE)
    public ResponseEntity deleteCoffeeById(@PathVariable("id") UUID id) {
        coffeeService.deleteCoffeeById(id);
        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/api/v1/coffee/{id}")
    public ResponseEntity patchCoffeeById(@PathVariable("id") UUID id, @RequestBody Coffee coffee) {
        coffeeService.patchCoffee(id, coffee);
        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }


}
