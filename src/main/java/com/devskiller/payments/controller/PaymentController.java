package com.devskiller.payments.controller;

import com.devskiller.payments.dto.NewPaymentDto;
import com.devskiller.payments.dto.PaymentDto;
import com.devskiller.payments.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public String processPayment(@RequestBody @Valid NewPaymentDto dto) {
        return String.valueOf(paymentService.processPayment(dto));
    }

    @GetMapping("/{accountNo}")
    public List<PaymentDto> getAccountPayments(@PathVariable String accountNo) {
        return paymentService.getAccountPayments(accountNo);
    }
}