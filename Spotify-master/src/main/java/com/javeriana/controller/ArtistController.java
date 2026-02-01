package com.javeriana.controller;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Artist;
import com.javeriana.service.ArtistService;

import java.util.List;
import java.util.UUID;

public class ArtistController {
    private ArtistService artistService;

    public ArtistController() {
        artistService = new ArtistService();
    }

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    public void addArtist(String name) throws AlreadyExistException, IllegalArgumentException {
        try {
            artistService.addArtist(name);
        } catch (IllegalArgumentException | AlreadyExistException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteArtist(UUID id) throws NotFoundException {
        try {
            artistService.deleteArtist(id);
        } catch (IllegalArgumentException | AlreadyExistException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<Artist> getArtists() {
        return artistService.getArtists();
    }
}
