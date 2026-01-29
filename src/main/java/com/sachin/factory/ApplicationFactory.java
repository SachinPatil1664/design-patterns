package com.sachin.factory;

public class ApplicationFactory {

    public Notification getNotification(String type){
        if("SMS".equalsIgnoreCase(type)){
            return new SMSNotification();
        }
        else if("EMAIL".equalsIgnoreCase(type)){
            return new EmailNotification();
        }else{
            throw new RuntimeException("Notification type object not found for " +type);
        }
    }
}
