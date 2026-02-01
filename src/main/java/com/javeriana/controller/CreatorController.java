package com.javeriana.controller;

import java.util.Set;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Creator;
import com.javeriana.service.CreatorService;


public class CreatorController
{
    public static boolean followCreator(String creatorName) 
    {
        try {
            CreatorService.followCreator(creatorName);
        } catch (AlreadyExistException | NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static boolean unfollowCreator(String creatorName) 
    {
        try {
            CreatorService.unfollowCreator(creatorName);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static boolean addCreator(String name, boolean author) 
    {
        try {
            CreatorService.addCreator(name, author);
        } catch (IllegalArgumentException | AlreadyExistException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static boolean deleteCreator(String creatorName)
    {
        try {
            CreatorService.deleteCreator(creatorName);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static Set<Creator> getCreators() 
    {
        return CreatorService.getCreators();
    }

    public static void loadFromCSV(String filePath)
    {
        try {
            CreatorService.loadFromCSV(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void exportToCSV(String filePath) 
    {
        try {
            CreatorService.exportToCSV(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void saveBinaryFile(String filePath) 
    {
        try {
            CreatorService.saveBinaryFile(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void loadBinaryFile(String filePath)
    {
        try {
            CreatorService.loadBinaryFile(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}