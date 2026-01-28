package com.example.spring7.services;

import com.example.spring7.model.Wine;
import com.example.spring7.model.WineType;
import org.springframework.util.StringUtils;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class WineServiceImpl implements WineService {
    private Map<UUID, Wine> wineMap;

    public WineServiceImpl() {
        this.wineMap = new HashMap<>();

        Wine wine1 = Wine.builder()
                .id(UUID.randomUUID())
                .name("Chardonnay")
                .countryOfOrigin("France")
                .alcoholContent(13.5)
                .type(WineType.WHITE)
                .price(java.math.BigDecimal.valueOf(19.99))
                .createdAt(java.time.LocalDateTime.now())
                .modifiedAt(java.time.LocalDateTime.now())
                .build();

        Wine wine2 = Wine.builder()
                .id(UUID.randomUUID())
                .name("Merlot")
                .countryOfOrigin("Italy")
                .alcoholContent(14.0)
                .type(WineType.RED)
                .price(java.math.BigDecimal.valueOf(24.99))
                .createdAt(java.time.LocalDateTime.now())
                .modifiedAt(java.time.LocalDateTime.now())
                .build();

        Wine wine3 = Wine.builder()
                .id(UUID.randomUUID())
                .name("Rosé")
                .countryOfOrigin("Spain")
                .alcoholContent(12.5)
                .type(WineType.ROSE)
                .price(java.math.BigDecimal.valueOf(15.99))
                .createdAt(java.time.LocalDateTime.now())
                .modifiedAt(java.time.LocalDateTime.now())
                .build();

        wineMap.put(wine1.getId(), wine1);
        wineMap.put(wine2.getId(), wine2);
        wineMap.put(wine3.getId(), wine3);

    }

    @Override
    public List<Wine> listWines() {
        return new ArrayList<>(wineMap.values());
    }

    @Override
    public Wine getWineById(UUID id) {
        return wineMap.get(id);
    }

    @Override
    public Wine saveNewWine(Wine wine) {
        Wine savedWine = Wine.builder()
                .id(UUID.randomUUID())
                .name(wine.getName())
                .countryOfOrigin(wine.getCountryOfOrigin())
                .alcoholContent(wine.getAlcoholContent())
                .type(wine.getType())
                .price(wine.getPrice())
                .createdAt(java.time.LocalDateTime.now())
                .modifiedAt(java.time.LocalDateTime.now())
                .build();

        wineMap.put(savedWine.getId(), savedWine);

        return savedWine;
    }

    @Override
    public void updateWine(UUID wineId, Wine wine) {
        Wine existing = wineMap.get(wineId);
        existing.setName(wine.getName());
        existing.setCountryOfOrigin(wine.getCountryOfOrigin());
        existing.setAlcoholContent(wine.getAlcoholContent());
        existing.setType(wine.getType());
        existing.setPrice(wine.getPrice());
        existing.setModifiedAt(java.time.LocalDateTime.now());

        wineMap.put(wineId, existing);
    }

    @Override
    public void deleteWineById(UUID wineId) {
        Wine existing = wineMap.get(wineId);
        wineMap.remove(existing.getId());
    }

    @Override
    public void patchWineById(UUID wineId, Wine wine) {
        Wine existing = wineMap.get(wineId);
        if (wine.getName() != null) {
            existing.setName(wine.getName());
        }
        if (wine.getCountryOfOrigin() != null) {
            existing.setCountryOfOrigin(wine.getCountryOfOrigin());
        }
        if (StringUtils.hasText(String.valueOf(wine.getAlcoholContent()))) {
            existing.setAlcoholContent(wine.getAlcoholContent());
        }
        if (wine.getType() != null) {
            existing.setType(wine.getType());
        }
        if (wine.getPrice() != null) {
            existing.setPrice(wine.getPrice());
        }
        existing.setModifiedAt(java.time.LocalDateTime.now());
        wineMap.put(wineId, existing);
    }
}
