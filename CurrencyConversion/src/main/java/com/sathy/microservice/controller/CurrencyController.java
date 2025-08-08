package com.sathy.microservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sathy.microservice.data.CurrencyEntity;
import com.sathy.microservice.service.CurrencyService;

@RestController
public class CurrencyController {

    private static final Logger logger = LoggerFactory.getLogger(CurrencyController.class);

    @Autowired
    private CurrencyService currencyService;

    @GetMapping("/conversion/{from}/to/{to}/{quantity}")
    public ResponseEntity<CurrencyEntity> currencyConversion(
            @PathVariable("from") String from,
            @PathVariable("to") String to,
            @PathVariable("quantity") int quantity) {

        logger.warn("Request received for currency conversion from {} to {} with quantity {}", from, to, quantity);
        logger.info("Initiating conversion...");

        CurrencyEntity savedEntity = currencyService.currencyConversion(from, to, quantity);

        logger.warn("Response after conversion: {}", savedEntity);
        logger.info("Conversion completed successfully------------------------------------------------------");

        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "converted success")
                .body(savedEntity);
    }
}
