package com.sachin.abst.factory.payment;

public class CardPaymentProcessor implements PaymentProcessor{
    @Override
    public void pay(double amount) {
        System.out.println("Amount paid using card payment processor : " +amount);
    }
}
