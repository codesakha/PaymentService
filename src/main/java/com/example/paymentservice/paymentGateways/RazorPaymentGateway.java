package com.example.paymentservice.paymentGateways;

import com.razorpay.PaymentLink;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;

@Component
public class RazorPaymentGateway implements IPaymentGateways {

    @Value("${razor_key_secret}")
    private String razorSecretKey;

    @Value("${razor_key_id}")
    private String razorKeyId;

    @Override
    public String getPaymentLink(Long amount, String orderId, String phoneNo, String name) {
        try {
            RazorpayClient razorpay = new RazorpayClient(razorKeyId, razorSecretKey);
            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount",amount);
            paymentLinkRequest.put("currency","INR");
            paymentLinkRequest.put("accept_partial",true);
            paymentLinkRequest.put("first_min_partial_amount",100);
            paymentLinkRequest.put("expire_by",1798070399);
            paymentLinkRequest.put("reference_id",orderId);
            paymentLinkRequest.put("description","Payment for policy no #23456");
            JSONObject customer = new JSONObject();
            customer.put("name",phoneNo);
            customer.put("contact",name);
            customer.put("email","sagarbehare10@gmail.com");
            paymentLinkRequest.put("customer",customer);
            JSONObject notify = new JSONObject();
            notify.put("sms",true);
            notify.put("email",true);
            paymentLinkRequest.put("notify",notify);
            paymentLinkRequest.put("reminder_enable",true);
            JSONObject notes = new JSONObject();
            notes.put("policy_name","Life Insurance Policy");
            paymentLinkRequest.put("notes",notes);
            paymentLinkRequest.put("callback_url","https://example-callback-url.com/");
            paymentLinkRequest.put("callback_method","get");

            PaymentLink payment = razorpay.paymentLink.create(paymentLinkRequest);
            return payment.get("short_url");
        } catch (RazorpayException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }
}
