package com.sachin.abst.factory.payment;

public class PaymentApplication {
    private PaymentProcessor paymentProcessor;
    private RefundProcessor refundProcessor;

    public PaymentApplication(PaymentFactory factory){
        this.paymentProcessor  = factory.pay();
        this.refundProcessor = factory.refund();
    }

    public void pay(double amount){
        System.out.println("payment is triggered with amount : " +amount);
        paymentProcessor.pay(amount);

    }
    public void refund(double amount){
        System.out.println("refund is triggered with amount : " +amount);
        refundProcessor.refund(amount);

    }
}
