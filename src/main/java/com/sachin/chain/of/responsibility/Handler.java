package com.sachin.chain.of.responsibility;

public abstract class Handler {

    protected Handler next;

    public Handler setNext(Handler next){
        this.next = next;
        return this;
    }
    public  void handle(double amount){
        if(next!=null){
            next.handle(amount);
        }
    }


}
