package com.pit.msaggregatorservice.controller;

import com.pit.msaggregatorservice.dto.Payment;
import com.pit.msaggregatorservice.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/{customerId}")
    public List<Payment> getPayments(
            @PathVariable Long customerId) {

        return dashboardService
                .getPayments(customerId);
    }
}
