package com.pit.msaggregatorservice.service;

import com.pit.msaggregatorservice.client.PaymentClient;
import com.pit.msaggregatorservice.dto.Payment;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
@Service
@RequiredArgsConstructor
public class DashboardService {

    private final PaymentRetryService retryService;

    @CircuitBreaker(
            name = "paymentService",
            fallbackMethod = "circuitFallback"
    )
    public List<Payment> getPayments(
            Long customerId) {

        return retryService
                .getPaymentsWithRetry(customerId);
    }

    public List<Payment> circuitFallback(
            Long customerId,
            Exception ex) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        /*System.out.println(
                "Current Time: " +
                        LocalDateTime.now().format(formatter)*/
        );
        System.out.println(
                "Circuit Breaker Fallback : "
                        + ex.getClass().getSimpleName());

        return List.of(
                new Payment(
                        0L,
                        "FAILED",
                        0.0
                )
        );
    }
}