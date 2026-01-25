package com.example.spring7.services;

import com.example.spring7.model.Beer;

import java.util.UUID;

public interface BeerService {

    Beer getBeerById(UUID id);
}
