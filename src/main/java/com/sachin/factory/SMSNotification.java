package com.sachin.factory;

public class SMSNotification implements Notification{
    @Override
    public void sendNotification(String message) {
        System.out.println("Notification sent using SMS :: message " +message);

    }
}
