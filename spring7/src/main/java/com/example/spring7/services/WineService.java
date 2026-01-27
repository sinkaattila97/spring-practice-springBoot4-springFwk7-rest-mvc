package com.example.spring7.services;

import com.example.spring7.model.Wine;

import java.util.List;

public interface WineService {
    List<Wine> listWines();

    Wine getWineById(java.util.UUID id);

    Wine saveNewWine(Wine wine);
}
