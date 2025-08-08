package com.sathy.microservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.sathy.microservice.entity.CurrencyEntity;
import com.sathy.microservice.repository.CurrencyRepository;

@Service
public class CurrencyService {

    @Autowired
    private CurrencyRepository currencyRepository;

    public CurrencyEntity saveConversionRates(CurrencyEntity entity) {
        return currencyRepository.save(entity);
    }

    
    @Cacheable(value = "conversionRate", key = "#from + '_' + #to") // ✅ Valid expression
    public Double findByFromCurrencyIgnoreCaseAndToCurrencyIgnoreCase(String from, String to) {
    	System.out.println("this is db call get the exchange");
        var rates = currencyRepository.fromCurrencyAndToCurrency(from, to);
        if (rates.isEmpty()) {
            throw new RuntimeException("No conversion rate found for " + from + " to " + to);
        }
        return rates.get(0); // or apply logic to pick the latest/highest/etc.
    }

    }

