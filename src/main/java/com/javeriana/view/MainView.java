package com.javeriana.view;

import com.javeriana.view.menu.CustomerMenu; 
public class MainView 
{
    private CustomerMenu menu;
    
    public MainView() 
    {
        menu = new CustomerMenu();
    }

    public void start()
    {
        menu.showMenu();
    }
}
