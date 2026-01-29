package com.sachin.abst.factory.payment;

public class CardRefundProcessor implements RefundProcessor{
    @Override
    public void refund(double amount) {
        System.out.println("Card refund done with amount : "+ amount);
    }
}
