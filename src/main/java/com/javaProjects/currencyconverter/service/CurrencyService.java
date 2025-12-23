package com.javaProjects.currencyconverter.service;

import com.javaProjects.currencyconverter.client.ExchangeRateClient;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CurrencyService {

    private final ExchangeRateClient exchangeRateClient;

    public CurrencyService(ExchangeRateClient exchangeRateClient) {
        this.exchangeRateClient = exchangeRateClient;
    }

    public BigDecimal convert(String from, String to, BigDecimal amount) {
        BigDecimal rate = exchangeRateClient.getExchangeRate(from, to);
        return amount.multiply(rate);
    }
}
