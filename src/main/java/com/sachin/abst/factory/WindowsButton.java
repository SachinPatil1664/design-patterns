package com.sachin.abst.factory;

public class WindowsButton implements  Button{
    @Override
    public void click() {
        System.out.println("Windows button clicked");
    }
}
