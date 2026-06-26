package org.example.paymentservice.Service;

import org.example.paymentservice.Dto.InitiatePaymentDto;
import org.example.paymentservice.PaymentGateway.IPaymentGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private IPaymentGateway iPaymentGateway;

    public String getPaymentLink(Long amount, String paymentId, String phoneNumber, String name) {
        InitiatePaymentDto request = new InitiatePaymentDto();
        request.setPaymentId(paymentId);
        request.setName(name);
        request.setAmount(amount);
        request.setPhoneNumber(phoneNumber);

        return iPaymentGateway.getPaymentLink(request);

    }
}