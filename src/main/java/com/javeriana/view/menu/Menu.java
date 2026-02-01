package com.javeriana.view.menu;

import java.util.Scanner;

public abstract class Menu {
    protected static Scanner data = new Scanner(System.in);
    
    public abstract void showMenu();
}
