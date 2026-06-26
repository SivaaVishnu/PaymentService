package org.example.paymentservice.PaymentGateway;

import org.example.paymentservice.Dto.InitiatePaymentDto;

public interface IPaymentGateway {
    String getPaymentLink(InitiatePaymentDto request);

}
