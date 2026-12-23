package com.example.paymentservice;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PaymentRequestDto {
     private Long amount;
     private String orderId;
     private String phoneNo;
     private String name;
}