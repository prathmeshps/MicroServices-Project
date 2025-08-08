package com.sathy.microservice.data;

import java.time.LocalDateTime;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CurrencyEntity{
  @Id
  @GeneratedValue(strategy=GenerationType.AUTO)
  Long id;
  String fromCurrency;
  String toCurrency;
  int quantity;
  public static Double conversionRate=86.5;
  Double totalAmount;
  LocalDateTime time;
  
public CurrencyEntity() {
	super();
	// TODO Auto-generated constructor stub
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getFromCurrency() {
	return fromCurrency;
}
public void setFromCurrency(String fromCurrency) {
	this.fromCurrency = fromCurrency;
}
public String getToCurrency() {
	return toCurrency;
}
public void setToCurrency(String toCurrency) {
	this.toCurrency = toCurrency;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public Double getTotalAmount() {
	return totalAmount;
}
public void setTotalAmount(Double totalAmount) {
	this.totalAmount = totalAmount;
}
public LocalDateTime getTime() {
	return time;
}
public void setTime(LocalDateTime time) {
	this.time = time;
}
  
}