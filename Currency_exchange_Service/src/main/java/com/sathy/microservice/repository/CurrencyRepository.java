package com.sathy.microservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.sathy.microservice.entity.CurrencyEntity;

@Repository
public interface CurrencyRepository extends JpaRepository<CurrencyEntity, Long> {
	@Query("SELECT e.conversionRate FROM CurrencyEntity e WHERE LOWER(e.fromCurrency) = LOWER(:fromCurrency) AND LOWER(e.toCurrency) = LOWER(:toCurrency)")
	List<Double> fromCurrencyAndToCurrency(@Param("fromCurrency") String fromCurrency, @Param("toCurrency") String toCurrency);

}
