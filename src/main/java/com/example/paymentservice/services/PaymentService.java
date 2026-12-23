package com.example.paymentservice.services;

import com.example.paymentservice.paymentGateways.IPaymentGateways;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    @Autowired
    private IPaymentGateways paymentGateways;

    public String getPaymentLink(Long amount, String orderId, String phoneNo, String name){
        return paymentGateways.getPaymentLink(amount, orderId, phoneNo, name);
    }
}
