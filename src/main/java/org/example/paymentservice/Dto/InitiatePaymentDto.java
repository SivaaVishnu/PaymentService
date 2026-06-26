package org.example.paymentservice.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InitiatePaymentDto {
    Long amount;
    String paymentId;
    String phoneNumber;
    String name;
}