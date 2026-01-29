package com.sachin.abst.factory.payment;

public interface PaymentFactory {
    PaymentProcessor pay();
    RefundProcessor refund();
}
