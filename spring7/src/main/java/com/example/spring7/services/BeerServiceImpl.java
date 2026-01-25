package com.example.spring7.services;

import com.example.spring7.model.Beer;
import com.example.spring7.model.BeerStyle;

import java.util.UUID;

public class BeerServiceImpl implements BeerService {
    @Override
    public Beer getBeerById(UUID id) {
        return Beer.builder()
                .id(id)
                .version(1)
                .beerName("Galaxy Cat")
                .beerStyle(BeerStyle.PALE_ALE)
                .upc("123456789012")
                .price(new java.math.BigDecimal("12.99"))
                .quantityOnHand(122)
                .createdDate(java.time.LocalDateTime.now())
                .updateDate(java.time.LocalDateTime.now())
                .build();
    }
}
