

package com.sathy.microservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.sathy.microservice.entity.CurrencyEntity;
import com.sathy.microservice.service.CurrencyService;

@RestController
public class CurrencyController {

    @Autowired
    private CurrencyService currencyService;

    @PostMapping("/currencyrates")
    public ResponseEntity<CurrencyEntity> saveConversionRates(@RequestBody CurrencyEntity entity) {
        CurrencyEntity savedRate = currencyService.saveConversionRates(entity);
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "Saved rate successfully")
                .body(savedRate);
    }

    @GetMapping("/rate")
    public ResponseEntity<?> getConversionRate(@RequestParam String from, @RequestParam String to) {
    	
        Double rate = currencyService.findByFromCurrencyIgnoreCaseAndToCurrencyIgnoreCase(from, to);
        if (rate != null) {
            return ResponseEntity.status(HttpStatus.OK)
                    .header("info", "Data retrieved")
                    .body(rate);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .header("info", "Rate not found")
                    .body("Conversion rate not available");
        }
    }
}
