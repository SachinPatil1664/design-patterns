package com.sachin.abst.factory;

import javax.swing.plaf.synth.SynthTextAreaUI;

public class MacButton implements Button{
    @Override
    public void click() {
        System.out.println("Mac button clicked");
    }
}
