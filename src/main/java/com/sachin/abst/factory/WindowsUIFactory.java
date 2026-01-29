package com.sachin.abst.factory;

public class WindowsUIFactory implements  UIFactory{
    @Override
    public Button button() {
        return new WindowsButton();
    }

    @Override
    public CheckBox check() {
        return new WindowsCheckBox();
    }
}
