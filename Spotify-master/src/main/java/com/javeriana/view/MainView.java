package com.javeriana.view;

public class MainView {
    private MenuView menuView;
    public MainView() {
        menuView = new MenuView();
    }

    public void start(){
        menuView.showMain();
    }
}
