package com.sachin.chain.of.responsibility;

public class CORDemo {
    public static void main(String[] args) {
        Handler level1 = new LevelOneApproval();
        Handler level2 = new LevelTwoApproval();
        level1.setNext(level2);
        level1.handle(50000);
    }
}
