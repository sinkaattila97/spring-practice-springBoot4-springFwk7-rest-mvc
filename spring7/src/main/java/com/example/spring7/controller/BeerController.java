package com.example.spring7.controller;

import com.example.spring7.model.Beer;
import com.example.spring7.services.BeerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@AllArgsConstructor
@RestController
public class BeerController {
    private final BeerService beerService; //without @AllArgsConstructor we need to create constructor here, else error (Check in compiled class file)

    @RequestMapping("/api/v1/beer")
    public List<Beer> listBeers(){
        return beerService.listBeers();
    }

    public Beer getBeerById(java.util.UUID id) {

        log.debug("In BeerController.getBeerById()");

        return beerService.getBeerById(id);
    }


}
