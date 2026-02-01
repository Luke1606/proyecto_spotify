package com.javeriana.controller;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import com.javeriana.exception.FunctionNotAccessibleException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Playlist;
import com.javeriana.model.Content;
import com.javeriana.service.PlaylistService;

public class PlaylistController 
{
    public static void createPlaylist(String name) 
    {
        try {
            PlaylistService.addPlaylist(name);
        } catch (NotFoundException | IllegalArgumentException | FunctionNotAccessibleException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void renamePlaylist(String name, String newName)
    {
        try {
            PlaylistService.editPlaylist(name, newName);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void removePlaylist(String name) {
        try {
            PlaylistService.removePlaylist(name);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void addContentToPlaylist(String playlistName, String contentName) {
        try {
            PlaylistService.addContentToPlaylist(playlistName, contentName);
        } catch (NotFoundException | FunctionNotAccessibleException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void removeContentFromPlaylist(String playlistName, String contentName) {
        try {
            PlaylistService.removeContentFromPlaylist(playlistName, contentName);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static Set<Playlist> getPlaylists() {
        try {
            return PlaylistService.getCustomerPlaylists();
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return new HashSet<>();
        }
    }  

    public static Set<Content> getContentInPlaylist(String playlistName) throws NotFoundException {
        return PlaylistService.getContentInPlaylist(playlistName);
    }

    public static String playPlaylist(String playlistName){
        return PlaylistService.play(playlistName);
    }

    public static void loadFromCSV(String filePath)
    {
        try {
            PlaylistService.loadFromCSV(filePath);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void exportToCSV(String filePath) 
    {
    try {       
        PlaylistService.exportToCSV(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void saveBinaryFile(String filePath) 
    {
        try {
            PlaylistService.saveBinaryFile(filePath);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void loadBinaryFile(String filePath)
    {
        try {
            PlaylistService.loadBinaryFile(filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
