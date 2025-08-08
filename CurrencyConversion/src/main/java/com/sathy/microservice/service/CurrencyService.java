package com.sathy.microservice.service;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathy.microservice.data.CurrencyEntity;
import com.sathy.microservice.feign.FeignClient;
import com.sathy.microservice.repository.CurrencyRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class CurrencyService {

    private static final Logger logger = LoggerFactory.getLogger(CurrencyService.class);

    @Autowired
    private CurrencyRepository currencyRepository;

    @Autowired
    private FeignClient feignClient;

    public CurrencyEntity currencyConversion(String from, String to, int quantity) {
        CurrencyEntity request = new CurrencyEntity();
        request.setFromCurrency(from);
        request.setToCurrency(to);
        request.setQuantity(quantity);
        return convert(request);
    }

    @CircuitBreaker(name = "myCircuitBreaker", fallbackMethod = "getFallBackDetails")
    public CurrencyEntity convert(CurrencyEntity request) {
        String from = request.getFromCurrency();
        String to = request.getToCurrency();
        int quantity = request.getQuantity();

        logger.warn("Calling currency-exchange service for rate from {} to {}", from, to);

        Double rate = feignClient.getConversionRate(from, to);

        if (rate == null) {
            throw new RuntimeException("Conversion rate not found for " + from + " to " + to);
        }

        CurrencyEntity entity = new CurrencyEntity();
        entity.setFromCurrency(from);
        entity.setToCurrency(to);
        entity.setQuantity(quantity);
        entity.setTotalAmount(rate * quantity);
        entity.setTime(LocalDateTime.now());

        logger.info("Conversion successful. Rate: {}, Total Amount: {}", rate, entity.getTotalAmount());

        return currencyRepository.save(entity);
    }

    public CurrencyEntity getFallBackDetails(CurrencyEntity request, Throwable ex) {
        logger.error("Currency exchange service failed. Executing fallback method. Reason: {}", ex.getMessage());

        CurrencyEntity entity = new CurrencyEntity();
        entity.setFromCurrency(request.getFromCurrency());
        entity.setToCurrency(request.getToCurrency());
        entity.setQuantity(request.getQuantity());
        entity.setTotalAmount(1.0); // fallback rate
        entity.setTime(LocalDateTime.now());

        return currencyRepository.save(entity);
    }
}
