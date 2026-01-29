package com.sachin.chain.of.responsibility;

public class LevelTwoApproval extends Handler{
    @Override
    public void handle(double amount) {
        if(amount>=40000){
            System.out.println("!!!! Approved by Level2 Approval !!!!");
        }
        super.handle(amount);
    }
}
