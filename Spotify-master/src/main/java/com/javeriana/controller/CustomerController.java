package com.javeriana.controller;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Playlist;
import com.javeriana.service.ArtistService;
import com.javeriana.service.CustomerService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CustomerController {
    private CustomerService customerService;

    public CustomerController() {
        customerService = new CustomerService(new ArtistService());
    }

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    public boolean login(String username, String password) throws NotFoundException {
        try{
            customerService.login(username, password);
            return true;
        } catch (IllegalArgumentException | AlreadyExistException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public void registerCustomer(String username, String password, String name, String lastName, int age)
            throws AlreadyExistException, IllegalArgumentException {
        try {
            customerService.registerCustomer(username, password, name, lastName, age);
        } catch (IllegalArgumentException | AlreadyExistException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteCustomer(String username) throws NotFoundException {
        try{
            customerService.deleteCustomer(username);
        } catch (IllegalArgumentException | AlreadyExistException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    /* Gestion de mis artistas*/
    public void followArtist(String artistId) throws NotFoundException {
        try {
            customerService.followArtist(artistId);
        } catch (IllegalArgumentException | AlreadyExistException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void unfollowArtist(String artistId) throws NotFoundException {
        try {
            customerService.unfollowArtist(artistId);
        } catch (IllegalArgumentException | NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /*Gestion de mis playlist y canciones*/
    public List<Playlist> getPlaylists() {
        try {
            return customerService.getPlaylists();
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    public void createPlaylist(String name) {
        try {
            UUID newId = UUID.randomUUID();
            Playlist newPlaylist = new Playlist(newId, name);
            customerService.addPlaylist(newPlaylist);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void removePlaylist(String name) {
        try {
            customerService.removePlaylist(name);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void addSongToPlaylist(String playlistId, String songId) {
        try {
            customerService.addSongToPlaylist(playlistId, songId);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void removeSongFromPlaylist(String playlistName, String songName) {
        try {
            customerService.removeSongFromPlaylist(playlistName, songName);
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void logout() throws NotFoundException {
        try{
            customerService.logout();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
