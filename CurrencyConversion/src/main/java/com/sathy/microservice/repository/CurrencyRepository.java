package com.sathy.microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sathy.microservice.data.CurrencyEntity;

public interface CurrencyRepository extends JpaRepository<CurrencyEntity, Long>{

}