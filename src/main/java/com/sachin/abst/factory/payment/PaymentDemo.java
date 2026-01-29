package com.sachin.abst.factory.payment;

public class PaymentDemo {
    public static void main(String[] args) {
        String paymentType  = "card";
        PaymentFactory  paymentFactory;
        if("card".equalsIgnoreCase(paymentType)){
            paymentFactory = new CardPaymentFactory();
        }else{
            paymentFactory = new UPIPaymentFactory();
        }
        PaymentApplication application = new PaymentApplication(paymentFactory);
        application.pay(200000);
        application.refund(200);
    }
}
