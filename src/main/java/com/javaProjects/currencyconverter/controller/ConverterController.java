package com.javaProjects.currencyconverter.controller;

import com.javaProjects.currencyconverter.service.CurrencyService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

@RestController
@RequestMapping("/api/convert")
public class ConverterController {
    private final CurrencyService currencyService;

    public ConverterController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping
    public BigDecimal convert(@RequestParam String from,
                              @RequestParam String to,
                              @RequestParam BigDecimal amount) {
        BigDecimal result = currencyService.convert(from, to, amount);
        return result.setScale(2, RoundingMode.HALF_UP);
    }

}
