package com.example.spring7.services;

import com.example.spring7.model.BeansOrigin;
import com.example.spring7.model.Coffee;
import com.example.spring7.model.MilkType;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class CoffeeServiceImpl implements CoffeeService {
    private Map<UUID, Coffee> coffeeMap;

    public CoffeeServiceImpl(){
        this.coffeeMap = new HashMap<>();

        Coffee coffee1 = Coffee.builder()
                .id(UUID.randomUUID())
                .drinkName("Espresso")
                .beansOrigin(BeansOrigin.ETHIOPIA)
                .altitude(1500)
                .roastType("Medium")
                .price(BigDecimal.valueOf(2.50))
                .milkType(MilkType.NONE)
                .createdAt(LocalDateTime.now())
                .modifiedAt(null)
                .build();

        Coffee coffee2 = Coffee.builder()
                .id(UUID.randomUUID())
                .drinkName("Latte")
                .beansOrigin(BeansOrigin.COLOMBIA)
                .altitude(1200)
                .roastType("Light")
                .price(BigDecimal.valueOf(3.50))
                .milkType(MilkType.WHOLE)
                .createdAt(LocalDateTime.now())
                .modifiedAt(null)
                .build();

        Coffee coffee3 = Coffee.builder()
                .id(UUID.randomUUID())
                .drinkName("Cappuccino")
                .beansOrigin(BeansOrigin.BRAZIL)
                .altitude(1300)
                .roastType("Dark")
                .price(BigDecimal.valueOf(3.00))
                .milkType(MilkType.SKIM)
                .createdAt(LocalDateTime.now())
                .modifiedAt(null)
                .build();

        coffeeMap.put(coffee1.getId(), coffee1);
        coffeeMap.put(coffee2.getId(), coffee2);
        coffeeMap.put(coffee3.getId(), coffee3);
    }

    @Override
    public List<Coffee> getAllCoffees() {
        return coffeeMap.values().stream().toList();
    }

    @Override
    public Coffee getCoffeeById(UUID id) {
        return coffeeMap.values().stream()
                .filter(coffee -> coffee.getId().toString().equals(id.toString()))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Coffee saveNewCoffee(Coffee coffee) {
        Coffee newCoffee = Coffee.builder()
                .id(UUID.randomUUID())
                .drinkName(coffee.getDrinkName())
                .beansOrigin(coffee.getBeansOrigin())
                .altitude(coffee.getAltitude())
                .roastType(coffee.getRoastType())
                .price(coffee.getPrice())
                .milkType(coffee.getMilkType())
                .createdAt(LocalDateTime.now())
                .modifiedAt(null)
                .build();

        coffeeMap.put(newCoffee.getId(), newCoffee);
        return newCoffee;
    }

    @Override
    public void updateCoffee(UUID id, Coffee coffee) {
        Coffee existingCoffee = coffeeMap.get(id);
        if (existingCoffee != null) {
            existingCoffee.setDrinkName(coffee.getDrinkName());
            existingCoffee.setBeansOrigin(coffee.getBeansOrigin());
            existingCoffee.setAltitude(coffee.getAltitude());
            existingCoffee.setRoastType(coffee.getRoastType());
            existingCoffee.setPrice(coffee.getPrice());
            existingCoffee.setMilkType(coffee.getMilkType());
            existingCoffee.setModifiedAt(LocalDateTime.now());

            coffeeMap.put(id, existingCoffee);
        }
    }

    @Override
    public void deleteCoffeeById(UUID id) {
        Coffee existingCoffee = coffeeMap.get(id);
        if (existingCoffee != null) {
            coffeeMap.remove(id);
        }
    }

    @Override
    public void patchCoffee(UUID id, Coffee coffee) {
        Coffee existingCoffee = coffeeMap.get(id);

        if (existingCoffee != null) {
            if (coffee.getDrinkName() != null) {
                existingCoffee.setDrinkName(coffee.getDrinkName());
            }
            if (coffee.getBeansOrigin() != null) {
                existingCoffee.setBeansOrigin(coffee.getBeansOrigin());
            }
            if (coffee.getAltitude() != null) {
                existingCoffee.setAltitude(coffee.getAltitude());
            }
            if (coffee.getRoastType() != null) {
                existingCoffee.setRoastType(coffee.getRoastType());
            }
            if (coffee.getPrice() != null) {
                existingCoffee.setPrice(coffee.getPrice());
            }
            if (coffee.getMilkType() != null) {
                existingCoffee.setMilkType(coffee.getMilkType());
            }
            existingCoffee.setModifiedAt(LocalDateTime.now());

            coffeeMap.put(id, existingCoffee);
        }
    }
}
