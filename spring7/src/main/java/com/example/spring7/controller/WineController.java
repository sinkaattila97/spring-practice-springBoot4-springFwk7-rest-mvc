package com.example.spring7.controller;

import com.example.spring7.model.Wine;
import com.example.spring7.services.WineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class WineController {
    private final WineService wineService;

    @RequestMapping("/api/v1/wine")
    public List<Wine> listWines() {
        return wineService.listWines();
    }

    @RequestMapping(value = "/api/v1/wine/{wineId}", method = RequestMethod.GET)
    public Wine getWineById(@PathVariable("wineId") UUID wineId) {
        return wineService.getWineById(wineId);
    }

    @RequestMapping(value = "/api/v1/wine", method = RequestMethod.POST)
    public ResponseEntity saveNewWine(@RequestBody Wine wine) {
        Wine savedWine = wineService.saveNewWine(wine);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Location", "/api/v1/wine/" + savedWine.getId().toString());

        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @RequestMapping(value = "/api/v1/wine/{wineId}", method = RequestMethod.PUT)
    public ResponseEntity updateWineById(@PathVariable("wineId") UUID wineId, @RequestBody Wine wine) {
        wineService.updateWine(wineId, wine);
        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }

    @RequestMapping(value = "/api/v1/wine/{wineId}", method = RequestMethod.DELETE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWineById(@PathVariable("wineId") UUID wineId) {
        wineService.deleteWineById(wineId);
    }

    @PatchMapping("/api/v1/wine/{wineId}")
    public ResponseEntity patchWineById(@PathVariable("wineId") UUID wineId, @RequestBody Wine wine) {
        wineService.patchWineById(wineId, wine);
        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }

}
