package com.javeriana.controller;

import java.io.IOException;
import java.util.Set;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Content;
import com.javeriana.service.ContentService;

public class ContentController 
{
    public static boolean addContent(String name, String genre, String album, int duration, boolean isSong) 
    {
        try {
            ContentService.addContent(name, genre, album, duration, isSong);
        } catch (IllegalArgumentException | AlreadyExistException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static boolean addCreatorToContent(String contentName, String creatorName){
        try {
            ContentService.addCreatorToContent(contentName, creatorName);
        } catch (NotFoundException | AlreadyExistException e) {
            System.out.println("Error :" + e.getMessage());
            return false;
        }
        return true;
    }

    public static boolean removeContent(String contentName)
    {
        try {
            ContentService.removeContent(contentName);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public static Content getContent(String contentName)
    {
        try {
            return ContentService.getContentByName(contentName);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public static Set<Content> getContents() 
    {
        return ContentService.getContents();
    }

    public static void loadFromCSV(String filePath)
    {
        try {
            ContentService.loadFromCSV(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void exportToCSV(String filePath) 
    {
        try {
            ContentService.exportToCSV(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void saveBinaryFile(String filePath) 
    {
        try {
            ContentService.saveBinaryFile(filePath);
        } catch (IOException e) {
            e.getMessage();
        }
    }

    public static void loadBinaryFile(String filePath)
    {
        try {
            ContentService.loadBinaryFile(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
