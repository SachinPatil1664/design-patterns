package com.sachin.abst.factory.payment;

public class UPIRefundProcessor implements RefundProcessor{
    @Override
    public void refund(double amount) {
        System.out.println("UPI payment refunded with amount : " +amount);
    }
}
