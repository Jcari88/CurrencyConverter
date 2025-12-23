package com.javaProjects.currencyconverter.dto;

import java.math.BigDecimal;

public record ConvertCurrencyRequest(String from,
                                     String to,
                                     BigDecimal amount) {

}
