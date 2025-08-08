package com.sathy.microservice.feign;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@org.springframework.cloud.openfeign.FeignClient(name = "currency-exchange")
public interface FeignClient {

	 @GetMapping("/rate")
	    Double getConversionRate(@RequestParam("from") String from,
	                             @RequestParam("to") String to);
	}