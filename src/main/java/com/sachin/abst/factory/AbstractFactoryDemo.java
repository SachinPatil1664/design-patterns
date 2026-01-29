package com.sachin.abst.factory;

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        String os = "Mac";
        UIFactory uiFactory;
        if("Windows".equalsIgnoreCase(os)){
            uiFactory = new WindowsUIFactory();
        }else{
            uiFactory = new MacUIFactory();
        }
        Application application = new Application(uiFactory);
        application.uiRender();
    }
}
