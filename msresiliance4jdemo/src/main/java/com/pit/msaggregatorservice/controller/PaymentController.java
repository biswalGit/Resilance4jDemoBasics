package com.pit.msaggregatorservice.controller;

import com.pit.msaggregatorservice.dto.Payment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @GetMapping("/customer/{customerId}")
    public List<Payment> getPayments(
            @PathVariable Long customerId)
            throws Exception {

        return List.of(
                new Payment(
                        1L,
                        "SUCCESS",
                        5000.0
                )
        );
    }
}
