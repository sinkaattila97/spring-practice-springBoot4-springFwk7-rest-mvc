package com.example.spring7.controller;

import com.example.spring7.model.Beer;
import com.example.spring7.services.BeerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;

@Slf4j
@AllArgsConstructor
@Controller
public class BeerController {
    private final BeerService beerService; //without @AllArgsConstructor we need to create constructor here, else error (Check in compiled class file)

    public Beer getBeerById(java.util.UUID id) {

        log.debug("In BeerController.getBeerById()");

        return beerService.getBeerById(id);
    }


}
