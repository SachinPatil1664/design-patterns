package com.sachin.abst.factory;

public class Application {
    private Button button;
    private CheckBox checkBox;

    public Application(UIFactory uiFactory){
        this.button = uiFactory.button();
        this.checkBox = uiFactory.check();
    }
    public void uiRender(){
        button.click();
        checkBox.check();
    }
}
