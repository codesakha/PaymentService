package com.example.paymentservice.paymentGateways;

public interface IPaymentGateways {
    String getPaymentLink(Long amount, String orderId, String phoneNo, String name);
}
