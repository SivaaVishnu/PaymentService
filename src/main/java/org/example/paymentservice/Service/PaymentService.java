package org.example.paymentservice.Service;

public interface PaymentService {
    public String getPaymentLink(Long amount, String paymentId, String phoneNumber, String name);
}
