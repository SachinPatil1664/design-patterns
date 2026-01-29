package com.sachin.chain.of.responsibility;

public class LevelOneApproval extends Handler{
    @Override
    public void handle(double amount) {
        if(amount<=20000){
            System.out.println("!!!! Approved by Level1 Approval !!!!");
        }
        super.handle(amount);
    }
}
