package com.example.spring7.services;

import com.example.spring7.model.Coffee;

import java.util.List;
import java.util.UUID;

public interface CoffeeService {

    List<Coffee> getAllCoffees();

    Coffee getCoffeeById(UUID id);

    Coffee saveNewCoffee(Coffee coffee);

    void updateCoffee(UUID id, Coffee coffee);

    void deleteCoffeeById(UUID id);

    void patchCoffee(UUID id, Coffee coffee);
}
