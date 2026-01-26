package com.example.spring7.controller;

import com.example.spring7.model.Wine;
import com.example.spring7.services.WineService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public class WineController {
    public WineService wineService;

    public WineController() {
    }

    @RequestMapping("/api/v1/wine")
    public List<Wine> listWines() {
        return wineService.listWines();
    }

    @RequestMapping(value = "/api/v1/wine/{wineId}", method = RequestMethod.GET)
    public Wine getWineById(@PathVariable("wineId") UUID wineId) {
        return wineService.getWineById(wineId);
    }

}
