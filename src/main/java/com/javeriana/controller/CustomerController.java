package com.javeriana.controller;

import java.io.IOException;
import java.util.Set;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Customer;
import com.javeriana.model.PremiumUser;
import com.javeriana.service.CustomerService;


public class CustomerController 
{
    public static boolean login(String username, String password) 
    {
        try{
            CustomerService.login(username, password);
        } catch (IllegalArgumentException | AlreadyExistException | NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static boolean registerCustomer(String username, String password, String name, String lastName, int age, boolean premium)
    {
        try {
            CustomerService.registerCustomer(username, password, name, lastName, age, premium);
        } catch (IllegalArgumentException | AlreadyExistException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static boolean deleteCustomer(String customerUsername)
    {
        try{
            CustomerService.deleteCustomer(customerUsername);
        } catch (NotFoundException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static boolean logout()
    {
        try{
            CustomerService.logout();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static Set<Customer> getCustomers() 
    {
        return CustomerService.getCustomers();
    }

    public static boolean isAuthenticatedCustomerPremium()
    {
        Customer customer;
        try {
            customer = CustomerService.getAuthenticatedCustomer();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return customer instanceof PremiumUser;
    }

    public static void loadFromCSV(String filePath)
    {
        try {
            CustomerService.loadFromCSV(filePath);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void exportToCSV(String filePath) 
    {
        try {
            CustomerService.exportToCSV(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void saveBinaryFile(String filePath) 
    {
        try {
            CustomerService.saveBinaryFile(filePath);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void loadBinaryFile(String filePath)
    {
        try {
            CustomerService.loadBinaryFile(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
