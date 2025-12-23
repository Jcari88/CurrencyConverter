package com.javaProjects.currencyconverter.client;

import com.javaProjects.currencyconverter.dto.ExchangeRateResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Component
public class ExchangeRateClient {

    private final WebClient webClient;

    public ExchangeRateClient(WebClient.Builder builder) {
        this.webClient = builder
                .baseUrl("https://api.frankfurter.app")
                .build();
    }

    public BigDecimal getExchangeRate(String from, String to) {
        if (from.equalsIgnoreCase(to)) {
            return BigDecimal.ONE;
        }

        String base = from.toUpperCase();
        String symbol = to.toUpperCase();

        Mono<ExchangeRateResponse> responseMono = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/latest")
                        .queryParam("base", base)
                        .queryParam("symbols", symbol)
                        .build())
                .retrieve()
                .bodyToMono(ExchangeRateResponse.class);

        ExchangeRateResponse response = responseMono.block();

        if (response == null || response.rates() == null || response.rates().isEmpty()) {
            throw new RuntimeException("Failed to fetch exchange rate: invalid response from Frankfurter API");
        }

        BigDecimal rate = response.rates().get(symbol);

        if (rate == null || rate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Unsupported currency pair or invalid rate: " + from + " to " + to);
        }

        return rate;
    }
}