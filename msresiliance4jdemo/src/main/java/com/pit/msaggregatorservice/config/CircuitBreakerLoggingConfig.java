package com.pit.msaggregatorservice.config;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.springframework.context.annotation.Configuration;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class CircuitBreakerLoggingConfig {

    private final CircuitBreakerRegistry registry;

    @PostConstruct
    public void logStateChanges() {

        CircuitBreaker circuitBreaker =
                registry.circuitBreaker("paymentService");

        circuitBreaker.getEventPublisher()
                .onStateTransition(event ->
                        System.out.println(
                                "CB STATE CHANGE: " +
                                        event.getStateTransition()
                        )
                );
    }
}