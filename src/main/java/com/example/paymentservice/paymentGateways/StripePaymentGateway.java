package com.example.paymentservice.paymentGateways;

import com.stripe.model.PaymentLink;
import com.stripe.param.PaymentLinkCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import com.stripe.StripeClient;
import com.stripe.exception.StripeException;
import com.stripe.param.PriceCreateParams;
import com.stripe.model.Price;

@Component
@Primary
public class StripePaymentGateway implements IPaymentGateways {
    @Value("${stripe_token_key}")
    private String stripeTokenKey;

    @Override
    public String getPaymentLink(Long amount, String orderId, String phoneNo, String name) {
        try {

            StripeClient client = new StripeClient(stripeTokenKey);
            Price price = getPrice(amount);

            PaymentLinkCreateParams params =
                    PaymentLinkCreateParams.builder()
                            .addLineItem(
                                    PaymentLinkCreateParams.LineItem.builder()
                                            .setPrice(price.getId())
                                            .setQuantity(1L)
                                            .build()
                            )
                            .setAfterCompletion(PaymentLinkCreateParams.AfterCompletion.builder()
                                    .setType(PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)
                                    .setRedirect(PaymentLinkCreateParams.AfterCompletion.Redirect.builder()
                                            .setUrl("/scaler.com")
                                            .build())
                                    .build())
                            .build();

            PaymentLink paymentLink = client.v1().paymentLinks().create(params);

            return paymentLink.getUrl();
        } catch (StripeException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }

    private Price getPrice(Long amount){
        try {
            StripeClient client = new StripeClient(stripeTokenKey);

            PriceCreateParams params =
                    PriceCreateParams.builder()
                            .setCurrency("usd")
                            .setUnitAmount(amount)
                            .setRecurring(
                                    PriceCreateParams.Recurring.builder()
                                            .setInterval(PriceCreateParams.Recurring.Interval.MONTH)
                                            .build()
                            )
                            .setProductData(
                                    PriceCreateParams.ProductData.builder().setName("Gold Plan").build()
                            )
                            .build();

            Price price = client.v1().prices().create(params);
            return price;
        } catch (StripeException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }
}