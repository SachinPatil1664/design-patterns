package com.sachin.abst.factory.payment;

public class UPIPaymentFactory implements PaymentFactory{
    @Override
    public PaymentProcessor pay() {
        return new UPIPaymentProcessor();
    }

    @Override
    public RefundProcessor refund() {
        return new UPIRefundProcessor();
    }
}
