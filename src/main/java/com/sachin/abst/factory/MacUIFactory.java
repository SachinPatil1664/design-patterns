package com.sachin.abst.factory;

public class MacUIFactory implements UIFactory{
    @Override
    public Button button() {
        return new MacButton();
    }

    @Override
    public CheckBox check() {
        return new MacCheckBox();
    }
}
