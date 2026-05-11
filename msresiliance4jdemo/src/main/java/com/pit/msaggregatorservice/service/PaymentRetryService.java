package com.pit.msaggregatorservice.service;

import com.pit.msaggregatorservice.client.PaymentClient;
import com.pit.msaggregatorservice.dto.Payment;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentRetryService {

    private final PaymentClient paymentClient;

    @Retry(
            name = "paymentService",
            fallbackMethod = "retryFallback"
    )
    public List<Payment> getPaymentsWithRetry(
            Long customerId) {

        System.out.println(
                "Calling Payment Service");

        return paymentClient
                .getPayments(customerId);
    }

    public List<Payment> retryFallback(
            Long customerId,
            Exception ex) {

        System.out.println(
                "Retry Fallback : "
                        + ex.getClass().getSimpleName());

        throw new RuntimeException(ex);
    }
}
