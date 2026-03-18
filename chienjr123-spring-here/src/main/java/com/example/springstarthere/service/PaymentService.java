package com.example.springstarthere.service;

import com.example.springstarthere.exception.NotEnoughMoneyException;
import com.example.springstarthere.model.PaymentDetails;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    public PaymentDetails processPayment() {
        throw new NotEnoughMoneyException();
    }
}
