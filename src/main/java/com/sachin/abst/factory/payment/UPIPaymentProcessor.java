package com.sachin.abst.factory.payment;

public class UPIPaymentProcessor implements PaymentProcessor{
    @Override
    public void pay(double amount) {
        System.out.println("UPI payment done with amount : " +amount);
    }
}
