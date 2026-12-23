package com.example.paymentservice.controllers;

import com.example.paymentservice.PaymentRequestDto;
import com.example.paymentservice.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public String initialPayment(@RequestBody PaymentRequestDto requestDto) {
        return paymentService.getPaymentLink(requestDto.getAmount(), requestDto.getOrderId(), requestDto.getPhoneNo(), requestDto.getName());
    }
}