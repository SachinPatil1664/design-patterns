package com.sachin.abst.factory.payment;

public class CardPaymentFactory implements PaymentFactory{
    @Override
    public PaymentProcessor pay() {
        return new CardPaymentProcessor();
    }

    @Override
    public RefundProcessor refund() {
        return new CardRefundProcessor();
    }
}
