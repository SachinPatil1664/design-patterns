package com.sachin.factory;

public class Demo {
    public static void main(String[] args) {
        ApplicationFactory factory = new ApplicationFactory();
        Notification email = factory.getNotification("sms");
        email.sendNotification("!!!! Hello world !!!!");
    }
}
