package com.ccsw.tutorial;

public class PayPalPaymentService implements PaymentService{

    @Override
    public void processPayment(double amount) {
        System.out.println("PayPal payment amount: "+amount);
    }
}
