package org.example.paymentservice.PaymentGateway;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.example.paymentservice.Dto.InitiatePaymentDto;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RazorpayPaymentGateway implements IPaymentGateway {

    @Autowired
    private RazorpayClient razorpayClient;

    @Override
    public String getPaymentLink(InitiatePaymentDto request) {
        try {
            JSONObject paymentLinkRequest = new JSONObject();

            paymentLinkRequest.put("amount", request.getAmount());
            paymentLinkRequest.put("currency", "INR");
            paymentLinkRequest.put("reference_id", request.getPaymentId());

            paymentLinkRequest.put("description",
                    "Payment for ID: " + request.getPaymentId());

            long expireBy = (System.currentTimeMillis() / 1000) + 3600;
            paymentLinkRequest.put("expire_by", expireBy);

            JSONObject customer = new JSONObject();
            customer.put("name", request.getName());
            customer.put("contact", request.getPhoneNumber());

            paymentLinkRequest.put("customer", customer);

            JSONObject notify = new JSONObject();
            notify.put("sms", true);
            notify.put("email", false);

            paymentLinkRequest.put("notify", notify);

            paymentLinkRequest.put("callback_url", "https://your-domain.com/callback");
            paymentLinkRequest.put("callback_method", "get");

            PaymentLink payment = razorpayClient.paymentLink.create(paymentLinkRequest);

            return payment.get("short_url");

        } catch (RazorpayException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}