package com.sachin.abst.factory;

public class WindowsCheckBox implements CheckBox{
    @Override
    public void check() {
        System.out.println("Windows check box checked");
    }
}
