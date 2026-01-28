package com.example.spring7.services;

import com.example.spring7.model.Wine;

import java.util.List;
import java.util.UUID;

public interface WineService {
    List<Wine> listWines();

    Wine getWineById(java.util.UUID id);

    Wine saveNewWine(Wine wine);

    void updateWine(UUID wineId, Wine wine);

    void deleteWineById(UUID wineId);

    void patchWineById(UUID wineId, Wine wine);
}
